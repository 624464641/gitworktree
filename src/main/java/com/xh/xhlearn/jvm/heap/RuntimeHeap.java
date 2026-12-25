package com.xh.xhlearn.jvm.heap;

public class RuntimeHeap {


    public static void main(String[] args) {
        long m =  Runtime.getRuntime().totalMemory() / 1024 /1024;
        System.out.println("m" +m );
        long mx =  Runtime.getRuntime().maxMemory()/ 1024 /1024;
        System.out.println("mx" +mx );


        System.out.println("m" +m*64.0 /1024 );
        System.out.println("mx" +mx*4.0 /1024 );


        /**
         * Heap
         * garbage-first heap   total 614400K, used 6656K [0x00000000da800000, 0x0000000100000000)
         * region size 1024K, 7 young (7168K), 0 survivors (0K)
         *   region size 1024K G1 回收器打破了传统连续分代的内存模型，它把整个堆切成了一个个大小相等的“小格子”，叫 Region。这里表示每个 Region 的大小是 1024K（1MB）
         *   7 young (7168K)： 在这些格子中，有 7个 格子当前被分配给了年轻代（Young Generation）。7 个格子 × 1024K = 7168K。新创建的对象（比如你代码里的 new Object()）就放在这些格子里面
         *   0 survivors (0K) ： 幸存者区（Survivor Space）是空的（0个格子）。在 G1 中，新生代由 Eden 区和 Survivor 区组成。这里说明可能因为程序刚启动就退出了，
         *   还没来得及发生一次垃圾回收（Minor GC），所以还没有对象被“筛选”进幸存者区
         * Metaspace       used 1242K, committed 1408K, reserved 1114112K
         *  这里讲的是元空间（Metaspace）。虽然它名字里带 Space，但它不属于堆内存（Heap），而是直接使用操作系统的本地内存（Native Memory）
         *  元空间里当前实际使用了 1242K 的内存。元空间存什么？存的是类的元数据（Class 结构、方法代码等）
         *  committed 1408K： 操作系统已经承诺分配给 JVM 使用的内存大小
         *  reserved 1114112K： JVM 向操作系统“预定”的虚拟内存大小（通常是 1GB 左右）。这就像向系统画了个大饼，说“我以后可能要占用这么多”，但实际上只拿了 committed 那么多
         * class space    used 100K, committed 192K, reserved 1048576K
         * 类的元数据其实分为两部分：一部分是 Klass 结构（实例信息等），另一部分是常量池等
         *  专门用来存放类的结构信息。
         */
    }


}
