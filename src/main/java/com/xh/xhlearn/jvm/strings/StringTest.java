package com.xh.xhlearn.jvm.strings;

import java.util.HashMap;

/**
 *  String 代表不可变的字符序列 简称 不可变性
 *    - 当对字符串重新赋值时 需要重写指定内存区域赋值 不能使用原有的value进行赋值  ** 字符串常量池中 只要修改 都是重新创建
 *    - 当对现有的字符串进行连续操作时 也需要重新指定内存区域赋值
 *    - 当调用String的replace（）方法修改指定字符或字符串时 也需要重新指定内存区域赋值 不能使用原有的value进行赋值
 *
 *  通过字面量的方式 区别于new 给一个字符串赋值 此时的字符串值声明在字符串常量池中
 *
 *  字符串常量池中 是不会存储相同内容的字符串的
 *   string polo是一个固定大小的hashtable  默认值大小长度是109 如果放进去string poll 的String非常多 就会造成hash冲突严重
 *   从而导致链表会很长 而链表长了之后直接会造成的影响就是当调用string.intern时性能大幅下降
 *
 *   -XX:StringTableSize 可设置StringTable的长度  jdk8之后最小为1009
 *
 *   jinfo -flag StringTableSize 5555(jps进程id)   // 65536
 *
 *
 *  常量池就是类似java系统级别提供的缓存  8种基本数据类型的常量池都是系统协调的  String
 *
 *   1.常量与常量的拼接结果在常量池  原理是编译期优化
 *   2. 常量池中不会存在相同内容的常量
 *   3. 只要其中有一个是变量 结果就在堆中 变量拼接的原理是StringBuilder
 *   4. 如果拼接的结果调用intern方法 则主动将常量池中还没有的字符串对象放入池中 并返回此对象地址
 *   5. 如果拼接符号的前后出现了变量  则相当于在堆空间中new String 具体的内容为拼接的结果
 *
 *   toString()类似于 new String()
 *
 *
 *
 */

public class StringTest {

    public static void main(String[] args) {
        String s1 = "a"+"b"+"c";   // 字面量定义的方式  abc存储在字符串常量池中
        String s2 = "abc";


        System.out.println(s1 == s2);
        System.out.println(s1);
        System.out.println(s2);
//        try {
//            Thread.sleep(100000000);
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        }

    }

}
