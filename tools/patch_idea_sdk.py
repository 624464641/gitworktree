#!/usr/bin/env python
# -*- coding: utf-8 -*-
"""
把 IntelliJ IDEA 的 JDK 源码指向 D:\\learn\\jdk（OpenJDK 28 源码树）。

做什么
------
1. 在 IDEA 全局 SDK 表 (jdk.table.xml) 里新增一个 SDK：
     名称   : "17 + OpenJDK28源码"
     运行时 : 仍是 C:/Program Files/Java/jdk-17.0.20.1   <- 保证能跑、能调试
     源码   : D:/learn/jdk/src/<module>/share|windows/classes
2. 把 xh-learn 工程的 Project SDK 指到这个新 SDK。

为什么这样设计
--------------
* 不改动原来的 "17" SDK —— 它的源码仍然精确对应 JDK 17，需要**精确单步进 JDK**
  时随时切回去。
* 新 SDK 只替换「源码路径」，classpath / 运行时 / 字节码版本全部保持 JDK 17，
  所以它能正常运行、正常断点；只是点进 JDK 内部时看到的是 JDK 28 的源码。
  ⚠ 版本不同 → 进 JDK 内部时**行号会错位**，适合阅读，不适合逐行调试。

用法
----
    # 1) 先看会改成什么样（不写盘）
    python patch_idea_sdk.py --dry-run

    # 2) 完全退出 IDEA 后，真正写入
    python patch_idea_sdk.py --apply

    # 3) 想还原：恢复最近一次备份
    python patch_idea_sdk.py --restore

所有写入都会先备份为 *.bak-<时间戳>。
"""
import argparse
import copy
import glob
import os
import shutil
import subprocess
import sys
import time
import xml.etree.ElementTree as ET

# --------------------------------------------------------------------------
# 可调参数
# --------------------------------------------------------------------------
JDK_HOME = "C:/Program Files/Java/jdk-17.0.20.1"   # 运行时 JDK（保持不变）
SRC_TREE = "D:/learn/jdk/src"                       # JDK 28 源码树
BASE_SDK = "17"                                     # 以哪个已有 SDK 为模板
NEW_SDK = "17 + OpenJDK28源码"                       # 新建 SDK 的名字
PROJECT = "D:/learn/xh-learn"                       # 要切换 SDK 的工程

# 平台专属源码目录：Windows 上只要 share + windows，不要 linux/macosx/aix/unix
PLATFORM_DIRS = ["share", "windows"]


# --------------------------------------------------------------------------
# 定位 IDEA 配置
# --------------------------------------------------------------------------
def find_idea_config_dir():
    cands = glob.glob(os.path.join(os.environ["APPDATA"], "JetBrains", "IntelliJIdea*"))
    cands = [c for c in cands
             if os.path.isfile(os.path.join(c, "options", "jdk.table.xml"))]
    if not cands:
        return None
    return max(cands, key=os.path.getmtime)


def idea_running():
    try:
        out = subprocess.run(
            ["tasklist", "/FI", "IMAGENAME eq idea64.exe", "/FO", "CSV", "/NH"],
            capture_output=True, text=True, errors="ignore").stdout or ""
    except Exception:
        return False
    return "idea64.exe" in out


# --------------------------------------------------------------------------
# XML 小工具
# --------------------------------------------------------------------------
def tag_name(el):
    return el.find("name").get("value") if el.find("name") is not None else None


def root_urls(roots_el, kind):
    """取 <roots><sourcePath><root type=composite> 下的 simple root url 列表。"""
    node = roots_el.find(kind)
    if node is None:
        return []
    comp = node.find("root")
    if comp is None:
        return []
    return [r.get("url") for r in comp.findall("root")]


def set_root_urls(roots_el, kind, urls):
    node = roots_el.find(kind)
    if node is None:
        node = ET.SubElement(roots_el, kind)
    for old in list(node):
        node.remove(old)
    comp = ET.SubElement(node, "root", {"type": "composite"})
    for u in urls:
        ET.SubElement(comp, "root", {"url": u, "type": "simple"})


# --------------------------------------------------------------------------
# 计算 JDK 28 源码根
# --------------------------------------------------------------------------
def collect_src_roots():
    """返回 {module: [source root url, ...]}，只收 share / windows。"""
    out = {}
    pat = os.path.join(SRC_TREE.replace("/", os.sep), "*", "*", "classes")
    for d in sorted(glob.glob(pat)):
        parts = d.replace("\\", "/").split("/")
        module, plat = parts[-3], parts[-2]
        if plat not in PLATFORM_DIRS:
            continue
        out.setdefault(module, []).append(d.replace("\\", "/"))
    return out


def module_of_jrt_url(url):
    """jrt://C:/.../jdk!/java.base  ->  java.base"""
    if "!/" in url:
        return url.split("!/", 1)[1].strip("/")
    return None


# --------------------------------------------------------------------------
# 主流程
# --------------------------------------------------------------------------
def build_plan(cfg_dir, dry):
    table_path = os.path.join(cfg_dir, "options", "jdk.table.xml")
    misc_path = os.path.join(PROJECT, ".idea", "misc.xml")

    tree = ET.parse(table_path)
    app = tree.getroot()
    table = None
    for comp in app:
        if comp.get("name") == "ProjectJdkTable":
            table = comp
            break
    if table is None:
        sys.exit("!! jdk.table.xml 里找不到 ProjectJdkTable")

    names = [tag_name(j) for j in table]
    print("现有 SDK : %s" % ", ".join(n or "?" for n in names))

    base = None
    for j in table:
        if tag_name(j) == BASE_SDK:
            base = j
            break
    if base is None:
        sys.exit("!! 模板 SDK %r 不存在" % BASE_SDK)

    src_roots = collect_src_roots()
    print("JDK28 源码根 : %d 个模块（share + windows）" % len(src_roots))

    cls_urls = root_urls(base.find("roots"), "classPath")
    old_src = root_urls(base.find("roots"), "sourcePath")
    fallback = {module_of_jrt_url(u): u for u in old_src}

    new_src, from28, fromzip = [], [], []
    for cls in cls_urls:
        mod = module_of_jrt_url(cls)
        if mod is None:
            continue
        if mod in src_roots:
            for p in src_roots[mod]:
                new_src.append("file://" + p)
            from28.append(mod)
        elif mod in fallback:
            new_src.append(fallback[mod])
            fromzip.append(mod)

    print("源码走 JDK28 树 : %d 个模块" % len(from28))
    print("源码退回 src.zip: %d 个模块 %s"
          % (len(fromzip), fromzip if len(fromzip) <= 12 else fromzip[:12] + ["..."]))

    new_sdk_el = copy.deepcopy(base)
    new_sdk_el.find("name").set("value", NEW_SDK)
    set_root_urls(new_sdk_el.find("roots"), "sourcePath", new_src)

    print()
    print("将写入 : %s" % table_path)
    print("        sdk %r  -> %d 个 source root" % (NEW_SDK, len(new_src)))
    print("        示例 : %s" % (new_src[:2] if new_src else "(空!)"))
    print("将写入 : %s" % misc_path)
    print("        project-jdk-name: %r -> %r"
          % (current_project_jdk(misc_path), NEW_SDK))
    return table, table_path, new_sdk_el, misc_path


def current_project_jdk(misc_path):
    if not os.path.isfile(misc_path):
        return None
    r = ET.parse(misc_path).getroot()
    for comp in r.iter("component"):
        if comp.get("name") == "ProjectRootManager":
            return comp.get("project-jdk-name")
    return None


def apply_plan(table_path, new_sdk_el, misc_path):
    # 备份
    ts = time.strftime("%Y%m%d-%H%M%S")
    shutil.copy2(table_path, table_path + ".bak-" + ts)
    if os.path.isfile(misc_path):
        shutil.copy2(misc_path, misc_path + ".bak-" + ts)
    print("备份 -> %s.bak-%s" % (table_path, ts))

    # 重新读一遍，改完写回（ElementTree 没有父指针，所以整棵树重走）
    tree = ET.parse(table_path)
    app = tree.getroot()
    table = next(c for c in app if c.get("name") == "ProjectJdkTable")
    for j in list(table):
        if tag_name(j) == NEW_SDK:      # 幂等：先删掉同名 SDK
            table.remove(j)
    table.append(new_sdk_el)
    ET.indent(tree, space="  ")
    tree.write(table_path, encoding="utf-8", xml_declaration=True)
    print("已写入 %s" % table_path)

    # 切工程 SDK
    if os.path.isfile(misc_path):
        mt = ET.parse(misc_path)
        for comp in mt.getroot().iter("component"):
            if comp.get("name") == "ProjectRootManager":
                comp.set("project-jdk-name", NEW_SDK)
        ET.indent(mt, space="  ")
        mt.write(misc_path, encoding="utf-8", xml_declaration=True)
        print("已写入 %s (project-jdk-name=%s)" % (misc_path, NEW_SDK))
    else:
        print("!! 找不到 %s，请手动在 Project Structure 里把 SDK 选成 %r"
              % (misc_path, NEW_SDK))


def restore(cfg_dir):
    table_path = os.path.join(cfg_dir, "options", "jdk.table.xml")
    misc_path = os.path.join(PROJECT, ".idea", "misc.xml")
    for p in (table_path, misc_path):
        baks = sorted(glob.glob(p + ".bak-*"))
        if baks:
            shutil.copy2(baks[-1], p)
            print("还原 %s  <-  %s" % (p, os.path.basename(baks[-1])))
        else:
            print("没有备份: %s" % p)


def main():
    ap = argparse.ArgumentParser()
    g = ap.add_mutually_exclusive_group(required=True)
    g.add_argument("--dry-run", action="store_true", help="只看计划，不写盘")
    g.add_argument("--apply", action="store_true", help="真正写入（需先关闭 IDEA）")
    g.add_argument("--restore", action="store_true", help="恢复最近一次备份")
    ap.add_argument("--force", action="store_true", help="IDEA 在跑时也强行写入")
    a = ap.parse_args()

    cfg = find_idea_config_dir()
    if not cfg:
        sys.exit("!! 找不到 IntelliJ IDEA 配置目录")
    print("IDEA 配置 : %s" % cfg)
    print("运行时 JDK: %s" % JDK_HOME)
    print("源码树   : %s" % SRC_TREE)
    print()

    if a.restore:
        restore(cfg)
        return

    if a.apply and idea_running() and not a.force:
        sys.exit("!! IDEA 正在运行 —— 现在写会被它退出时覆盖。\n"
                 "   请先完全退出 IntelliJ IDEA，再运行 --apply。")

    _, table_path, new_sdk_el, misc_path = build_plan(cfg, a.dry_run)
    if a.dry_run:
        print()
        print("[dry-run] 没有写入任何文件。确认无误后：关闭 IDEA -> --apply")
        return
    apply_plan(table_path, new_sdk_el, misc_path)
    print()
    print("完成。重新打开 IDEA，等索引跑完即可。")


if __name__ == "__main__":
    main()
