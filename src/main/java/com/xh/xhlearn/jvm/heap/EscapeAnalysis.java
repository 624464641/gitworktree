package com.xh.xhlearn.jvm.heap;

/**
 * 逃逸分析
 *  线程同步的代价是相当高的 同步的后果是降低并发性和性能
 *
 *  1. 栈上分配
 *  2. 同步省略： 如果一个对象被发现只能从一个线程被访问到 那么对于这个对象的操作可以不考虑同步
 *  3. 分离对象或者标量替换：有的对象可能不需要作为一个连续的内存结构也可以被访问到
 *    那么对象的结构可以不存储在内存而是存储在cpu寄存器中
 *
 *  标量： 一个无法再分解成更小的数据的数据
 * -xx:+EliminateAllocations 标量替换 默认打开 允许将对象打散分配在栈上 比如对象拥有id和name俩个字段
 *  那么这俩个字段将会被视为俩个独立的局部变量进行分配
 *
 */
public class EscapeAnalysis {


//    private EscapeAnalysis obj ;
//    public EscapeAnalysis getInstance(){
//        return  obj == null ? new EscapeAnalysis() : obj;
//    }
    public void f(){
        int a = 0;
    }

}
