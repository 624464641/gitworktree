package com.xh.xhlearn.jvm.strings;

/**
 *
 * 如果不是用双引号声明的String对象  可以使用String提供的inter方案 intern方法会从字符串常量池中查询当前字符串是否存在
 * 若不存在就会将当前字符串放入常量池中查询放前字符串是否存在  若不存在就会将当前字符串放入常量池中
 *
 *
 *
 *
 *
 */
public class InternTest {
    public static void main(String[] args) {
        String s = new String("11");
//        String s = new String("1") + new String("1"); // 这里只是在对空间开辟了 内存
//        s.intern();
        String s4 = "11"; // 在常量池中创建了 11 并且返回引用给s4
       // 在常量池中查看是否有 "11" 如果有则返回引用  这里如果有String s5 = s.intern()  那么s5就是11的引用地址
        System.out.println(s == s4);
    }
}
