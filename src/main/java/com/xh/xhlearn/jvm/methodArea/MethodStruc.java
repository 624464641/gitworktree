package com.xh.xhlearn.jvm.methodArea;

import java.io.Serializable;

/**
 * 每个加载的类型 (class interface enum annotation) jvm必须在方法区中存储一下的类型信息
 *
 *   1. 这个类的完整有效名称 全名 = 包名.类名
 *   2. 这个类型直接的完整有效名 对于interface或是 java.lang.object 都没有父类
 *   3.
 *
 *
 *   域(Field)信息 属性
 *    JVM必须在方法区中保存类型的所有域的相关信息以及域的声明顺序
 *    域的相关信息包括 域名称 域类型 域修饰符
 *
 *  javap -v -p ./MethodStruc >test.txt
 *
 *
 *
 *
 *  non-final 的类变量
 *
 *
 * 被声明为final的类变量的处理方式则不同 没个全局常量在编译的时候就会被分配了
 *
 *
 *
 */
public class MethodStruc extends Object implements Comparable<String> , Serializable {

    public void sayHello(){
        System.out.println("hello");
    }

    public int num = 10;

    public static String str = "测试方法";

    public void  test1(){
        int count = 20;
        System.out.println("count"+ count);
    }

    public static int test2(int cal){
        int result = 0;
        try{
            int value = 30;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return result;
    }








    @Override
    public int compareTo(String o) {
        return 0;
    }
}
