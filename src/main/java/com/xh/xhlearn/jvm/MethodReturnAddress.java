package com.xh.xhlearn.jvm;

/**
 *  方法返回地址Xtt123456
 *  存放调用该方法的pc寄存器的值
 *
 *  -> 一个方法的结束 有俩种
 *    执行引擎遇到任意一个方法返回的字节码指令 return 会有返回值传递给上层的方法调用着 简称正常完成出口
 *
 *    一个方法正常调用完成之后究竟需要使用哪一个返回指令还需要根据方法返回值的时间数据类型而定
 *    在字节码中 返回指令包含ireturn (当返回值是 boolean ， bute char short int 类型时 ) ireturn freturn  dreturn
 *    以及 areturn 另外还有一个return指令时void的方法
 *
 *
 *
 */
public class MethodReturnAddress {

    public static  void mehtod2(StringBuilder stringBuilder){
        stringBuilder.append("a");
        stringBuilder.append("b");
    }


    public static void main(String[] args) {
        StringBuilder s = new StringBuilder();
        new Thread(()->{
            s.append("a");
            s.append("b");
        }).start();

        mehtod2(s);
        System.out.println(s);
    }



}
