package com.xh.xhlearn.jvm.heap;

/**
 * jvm在进行gc的时候 并非每次都对 minor gc major gc full gc 一起回收的
 * 大部分时候 回收都是指新生代
 *
 * 针对hotspot vm的实现 它里面的区域又按照回收区域又分为俩大类 一种是部分收集 partial gc 一种是整堆收集 full gc
 *   部分收集(minor gc 、yong gc) 只是新生代的垃圾收集
 *   老年代收集(major gc / old gc ) 只是老年代的垃圾收集
 *      目前只有cms gc会有单独收集老年代的行为
 *      注意 很多时候major gc会和full gc混淆使用 需要具体分辨是老年代回收还是整堆回收
 *  当年轻代空间不足时 就会触发Minor gc 这里的年轻代满指eden代满 survivor满不会触发 每次minor gc 会清理年轻代内存
 *
 *
 *
 *
 *
 */
public class GCTest {

    public static void main(String[] args) {
        byte[] bytes = new byte[1024 * 1024 * 20];
    }

}
