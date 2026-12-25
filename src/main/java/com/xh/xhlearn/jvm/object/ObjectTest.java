package com.xh.xhlearn.jvm.object;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

/**
 * 
 * 创建对象的几种方式 
 *  new 
 *  class的newInstance()
 *
 *
 *
 *
 * 给对象的属性赋值的操作
 *
 * 1. 属性的默认初始化 2. 显示初始化 3.代码块中初始化 4. 构造中初始化
 * 
 *
 * 
 */
public class ObjectTest {

    public static void main(String[] args) throws NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException, CloneNotSupportedException {
        ObjectTest objectTest1 = new ObjectTest();
        ObjectTest objectTest = ObjectTest.class.getDeclaredConstructor().newInstance();
        Constructor constructor = Constructor.class.getDeclaredConstructor(ObjectTest.class).newInstance();// 可以调用空参和带参数的构造函数

        Object clone = objectTest1.clone();

    }

    public void a (){

    }



}
