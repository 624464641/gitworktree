package com.xh.xhlearn.jvm;

/**
 * 操作数栈
 *  可以使用 数组或 列表实现
 *  每一个独立的栈帧中 除了包含局部变量表之外 还包含一个 last in first out 的操作数栈 也可以称之为 表达式栈(experssion stack )
 *
 *  操作数栈在方法执行中 根据字节码指令 往栈中写入数据或者提取数据 即入栈/出栈
 *    -> 某些字节码指令将值压入操作数栈 其余的字节码指令将操作数取出栈使用它们后再把结果压入栈
 *
 * 作用：
 *  主要用于保存计算过程中间结果， 同时作为计算过程中变量临时的存储空间
 *  操作数栈就是jvm执行引擎的一个工作区 当一个方法刚开始执行的时候 一个新的栈帧也会随之被创建出来 这个方法栈操作数是空的
 *
 *  每一个操作数栈都会拥有一个明确的栈深度用于存储数值 其所需最大的深度在编译期就定义好了  保存在方法的code属性中 为max_stack的值
 *  栈中的任何一个元素都是可以任意的java数据类型
 *   -> 32bit的类型占用一个栈单位深度
 *   -> 64bit的类型占用俩个栈单位深度
 *
 * 如果被调用的方法带返回值的话 其返回值将会被压入当前栈的操作数栈中，并更新pc寄存器中下一条需要执行的字节码指令
 *
 *
 *
 *
 *
 */
public class OperandStack {
    public static void main(String[] args) {
        System.out.println(1);
    }

    // javap verbose ./
    private void testAddOperand(){
        byte i = 15;
        int j = 8;
        int k = i + j;
    }
}
