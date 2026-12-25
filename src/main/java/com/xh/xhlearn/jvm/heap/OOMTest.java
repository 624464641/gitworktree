package com.xh.xhlearn.jvm.heap;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 *  存储在jvm中的对象可以被划分为俩类
 *   1. 生命周期比较短的瞬时对象 这类对象在创建和消亡都非常迅速
 *   2. 对象生命周期非常长 在某些极端的情况下还能够与jvm的生命周期保持一致
 *
 *   java堆区进一步细分的话  可以划分为年轻代  老年代
 *     年轻代又可以划分为 eden空间 survivor0 survivor1
 *
 *
 *   配置新生代与老年代在堆结构的占比
 *    -XX:NewRatio=2 表示新生代占1 老年代占2 新生代老年代整个堆的1/3
 *    -XX:NewRatio=4 表示新生代1 老年代是4 新生代占老年代整个堆1/5
 *
 *    在hotspot中 Eden空间和另外俩个survivor 0 survivor 1 的比例是8:1:1
 *
 *    -XX:UseAdaptiveSizePolocy
 *    -XX:SurvivorRatio
 *
 *    几乎所有的对象都是在eden元区分配的  如果eden园区分配不下 就会进入老年代，但是绝大多数对象的销毁都是在新生代进行的
 *
 *
 *    -Xmn 设置新生代的大小
 *
 *    -Xss 虚拟机栈大小设置
 *    -Xms 堆区启始大小设置
 *    -Xmx 最大堆区设置
 *
 *   stw
 *   引用计数算法
 *   可达性分析算法
 *
 *   1. new的对象先放在eden
 *   2. eden满的时候  程序又要创建对象 jvm的垃圾回收器对eden园区进行垃圾回收 （Minor gc）将eden园区中的不再被其他对象引用的对象进行销毁
 *   再加载新的对象到eden
 *   3. 然后将eden辛村的剩余对象移动到survivor0
 *   4. 如果再次出发垃圾回收 此时上次幸存下来的放到幸存者0区的 没有回收 就放到survivor1
 *   5. 如果再次经历垃圾回收 此时会重新放回幸存者0区
 *   6 经历15次就可以去养老区
 *     -XX:MaxTenuringThreshold=
 *
 *     survivor区满的时候  不会触发gc
 *
 *
 *
 *
 *
 *
 *
 *
 *
 *
 *
 *
 */
public class OOMTest {
    byte[] s ;
    OOMTest(  int s ){
        this.s = new byte[s];
    }
    public static void main(String[] args) {
        List<OOMTest> a = new ArrayList<>();
        while (true){
            OOMTest picture = new  OOMTest( new Random().nextInt(1024 * 1024));
            a.add(picture);
            try {
                Thread.sleep(20);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
