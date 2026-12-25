package com.xh.xhlearn.jvm.methodArea;

/**
 *  所有的方法区在逻辑上是属于堆的一部分 但是一些简单的实现可能不会选择去进行垃圾收集或者进行压缩
 *  hotsportjvm而言 方法区还有一个别名叫做non-heap(非堆) 目的就是要和堆分开
 *  方法区看做是一块独立于java堆的内存空间
 *
 *  方法区的基本理解
 *   方法区 method area 与java堆一样  是线程共享的内存区域
 *   方法区在jvm启动时候被创建 并且它的实际物理内存空间中和java堆区一样都可以不连续的
 *   方法区的大小跟堆空间一样  可以选择固定大小或者可扩展
 *   方法区的大小决定了系统可以保存多个个类 如果系统定义了太多的类 导致方法区溢出 虚拟机同样会抛出内存溢出异常 outofmemoryerror
 *   关闭jvm 就会释放这个区域
 *
 *
 *
 *
 *
 *
 */
public class MethodAreaTest {


    /**
     * 方法区大小是可以调整的
     *  -XX:MetaspaceSize=100m
     *  -XX:MaxMetaspaceSize=100m 指定方法区大小(元数据区)
     *
     * @param args
     */


    /**
     * 如何解决OOM
     *
     * 1. 要解决oom异常或者heap space 的异常 一般的手段是首先通过内存映象分析工具 对dump出来的堆转存储快照进行分析
     *  重点 是确认内存中的对象是否是必要的 也就是要先分清楚到底是出现了内存泄漏 memory leak 还是内存溢出 memory overflow
     *
     * 2. 如果是内存泄漏 可进一步通过工具查看泄漏对象到gc roots的引用链 于是就能找到泄漏对象是通过怎么样的路径与gc  roots相关并导致
     * 垃圾收集无法自动回收他们的  掌握了泄漏对象的类型信息  以及gc roots 引用链的信息  就可以比较准确地定位出泄漏代码的位置
     *
     * 3. 如果不存在内存泄漏 换句话就是内存中对象确实都还必须存活着 那就应当检查虚拟机的堆参数 -Xmx -Xms 与机器物理内存对比看是否还可以调大
     * 从代码上检查是否存在某些对象生命周期过长 持有状态时间过长的情况 尝试减少程序运行期间的内存消耗
     *
     *
     *
     *  用于存储已被虚拟机加载的类型信息 常量 静态变量 即时编译器编译后的代码缓存等
     */


    public static void main(String[] args) {
        try {

        }catch (Exception e ){
            e.printStackTrace();
        }
    }


}
