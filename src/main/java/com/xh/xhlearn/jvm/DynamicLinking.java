package com.xh.xhlearn.jvm;

/**
 * 动态链接
 *  指向运行时常量池的方法引用
 *
 *  每个栈帧内部都包含一个指向运行时常量池中该帧所属方法的引用 包含这个引用的目的就是为了支持
 *  当前方法的代码能够实现动态链接 如 ： invokedynamic
 *
 *  java源文件被编译到字节码文件中时， 所有的变量和方法引用都作为符号引用 symbolic reference保存在
 *  class文件的常量池里 如： 描述一个方法调用了另外的其他方法时，就是通过常量池中指向方法的符号引用
 *  来表示 那么动态链接的作用就是为了将这些符号引用转换为调用发放的直接引用
 *
 *
 * constant pool
 *  就是为了提供一些符号和常量 便于指令的识别
 */
public class DynamicLinking {

    int num = 10;


    public static void main(String[] args) {

    }

    private void  methodA(){

        System.out.println("methodA()............");
    }
    private void  methodB(){
        System.out.println("methodB()............");
        methodA();
        num++;
    }
}
