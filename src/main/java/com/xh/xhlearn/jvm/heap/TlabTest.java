package com.xh.xhlearn.jvm.heap;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Thread local Allocation buffer
 *  堆区是线程共享区域 任何线程都可以访问到堆区中的共享数据
 *   由于对象实例的创建在jvm中非常频繁 因此在并发环境下从堆区中划分内存空间是线程不安全的
 *   为避免多个线程操作同一地址 需要使用加锁等机制 进而影响分配速度
 *
 *
 *
 */
public class TlabTest {

    private int age ;

    private String name;
    TlabTest(int age , String name){
        this.age = age;
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public static void main(String[] args) {

        List<TlabTest> list = new ArrayList<>();
        list.add(new TlabTest(1 , "1"));
        list.add(new TlabTest(2 , "2"));
        list.add(new TlabTest(3 , "3"));

        Map<String , List<TlabTest>> group = new LinkedHashMap<>();
        list.forEach(val->{
            group.computeIfAbsent(val.getName() , ignored-> new ArrayList<>()).add(val);
        });
        System.out.println(group);

    }




}
