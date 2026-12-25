package com.xh.xhlearn.jvm.heap;

import java.util.Objects;

/**
 *  方法区 和 堆  对应一个进程
 *  一个jvm实例只存在一个堆内存  堆也是java内存管理的核心区域
 *  java堆区在jvm启动时创建  其空间大小也就确定了  是jvm管理的最大一块内存
 * -Xms 10M -Xmx 10M
 *  所有对象的实例 以及 数组 都应当分配在堆上
 *
 *  数组和对象可能永远不会存储在栈上 因为栈帧中保存引用，这个引用指向对象或者数组在堆中的位置
 *  在方法结束后 堆中的对象不会马上被移除，仅仅在垃圾收集的时候才会被移除
 *  堆 是GC（garbage collection）
 *
 *
 *  现代垃圾收集器大部分都基于分代收集理论设计  堆空间细分为
 *  新生区 + 养老区 + 元空间
 *
 *  新生代
 *
 *
 *  java堆区用于存储java对象实例 那么堆的大小在jvm启动时就已经设定好了 大家可以通过 -Xmx 和 -Xms来进行设置
 *    -Xms 用于表示堆区的起始内存 等价与-XX:InitialHeapSize
 *        - 用来设置堆空间 (年轻代+老年代) 的初始化大小
 *        -X 是jvm的运行参数
 *        ms 是 memory start
 *
 *    -Xmx 则用于表示堆区的最大内存 等价于 -XX：MaxHeapSize
 *        -X 是jvm的运行参数
 *
 *
 *     默认情况下： 初始化内存大小： 物理电脑内存大小/64
 *                最大内存大小： 物理电脑内存大小/4
 *
 * jstat jvm在gc的时候的统计信息
 *
 *
 *
 */
public class HeapTes {

    int a= 0;

    HeapTes(int q ){
        this.a = q;
    }

    public static void main(String[] args) {
        // new #8 <com/xh/xhlearn/jvm/heap/HeapTes>
        HeapTes a1 = new HeapTes(1);
        HeapTes a2 = new HeapTes(2);

        // newarray 10 (int)
        int[] arr = new int[10];

        //  anewarray #2 <java/lang/Object> 字节码指令
        Object[] o = new Object[10];

//        System.out.println("................s");
//
//        try {
//            Thread.sleep(100000000);
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        }
//        System.out.println("................e");

    }
}
