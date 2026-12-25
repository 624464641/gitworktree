package com.xh.xhlearn.jvm;

import java.util.Objects;

/**
 * 虚拟机栈
 * 栈是运行时的单位  而堆是存储的单位
 *  即： 栈解决程序的运行时问题  即程序如何执行  或者说如何处理数据 堆解决的数据存储问题 即数据怎么放 放在哪里
 *
 * java virtual machine stack 早起也叫java栈 每个线程都在创建时都会创建一个虚拟机栈 其内部保存一个栈帧 stack frame
 *  对应着一此次的java方法调用 是线程私有的
 *
 *  作用： 主管java程序的运行 保存方法的局部变量 部分结果 并参与方法的调用和返回
 *
 *   jvm直接对java栈的操作 只有俩个  first in last out   queue first in first out
 *    1. 每个方法执行 伴随着进栈 (入栈 压栈)
 *    2. 执行结束后出栈
 *  对于栈来说 不存在垃圾回收问题
 *   1. GC OOM
 *
 *
 *  -Xss 设置栈的大小
 *
 *  栈中存储的是什么
 *  每个线程都有自己的栈 栈中的数据都是以栈帧的格式存在
 *  在这个线程上正在执行的每个方法都各自对应一个栈帧 stack frame  方法的开始 -> 入栈  方法的结束-> 出栈
 *  栈帧是一个内存区块 是一个数据集 维系着方法执行过程中的各种数据信息
 *
 *
 *
 *  栈帧的内部结构
 *   每个站在中存储着
 *    局部变量表 local variables
 *    操作数栈 operand stack (表达式栈)
 *    动态链接 dynamic linking 或者指向运行时常量池的方法引用
 *    方法返回地址 return address 或者方法正常退出或者异常退出的定义
 *    一些附加信息
 *
 *
 */
public class VirtualMachinaStackTest {

    public static void main(String[] args) {
        VirtualMachinaStackTest virtualMachinaStackTest = new VirtualMachinaStackTest();
        int mui= 12;
        virtualMachinaStackTest.methodA();
    }

    /**
     *
     public void methodA();
     descriptor: ()V
     flags: (0x0001) ACC_PUBLIC
     Code:
     stack=1, locals=3, args_size=1
     0: bipush        10   把一个单字节的常量（-128~127） 推入操作数栈 数字10被放到了工作台上
     2: istore_1    把栈顶的整数存到局部变量表中 _1 表示放到1号槽位 0号槽位被this占用了
     3: bipush        20
     5: istore_2
     6: aload_0     引用类型的数据推入操作数栈 _0 把0号槽位的数据拿上来 0号槽位存的是什么 隐藏的this 所以这步操作是
                    把当前对象自己放到工作台上
     7: invokevirtual #13                 // Method methodB:()V  是调用实例方法的指令 invokevirtual
     10: return
     LineNumberTable: 行号表
     line 24: 0
     line 25: 3
     line 26: 6
     line 27: 10
     LocalVariableTable:  局部变量表
     Start  Length  Slot  Name   Signature
     0      11     0  this   Lcom/xh/xhlearn/jvm/VirtualMachinaStackTest;
     3       8     1     i   I
     6       5     2     j   I
     */
    public void  methodA(){
        int i = 10;
        int j = 20;
        methodB(i , j);
    }

    public void  methodB(int a , int b ){
        int l = 30;
        int m = 40;
    }



    public  static  void  testxh(String ags){
        VirtualMachinaStackTest virtualMachinaStackTest = new VirtualMachinaStackTest();
        Object object = new Object();
        virtualMachinaStackTest.methodA();
        System.out.println(object);
    }


    /**
     * 局部变量表  -- 本地变量表 -- 局部变量数组 local variables
     *   最基本的存储单元是 slot (变量槽)
     *   局部变量表中存放编译期可知的各种基本数据类型(8种) 引用类型reference returnAddress类型
     *
     *
     *   定义为一个数字数组 主要用于存储方法参数和定义在方法体内的局部变量 这些数据类型包括各类基本数据类型
     *   对象引用(reference) 以及returnAddress 类型
     *  建立在现成的 栈上  是线程的私有数据 因此不存在数据安全问题
     *
     *  局部变量表所需的容量大小是在编译期内确定下来的 并保存在方法的code属性的maxumum local variables 数据项中
     *  在方法运行期间是不会改变局部变量表的大小的
     *
     * 在栈帧中 与性能调优关系最为密切的部分就是局部变量表在方法执行时 虚拟机使用局部变量表完成方法的传递
     * 局部变量表中的变量 也是重要的垃圾回收根节点 只要被局部变量表中直接或者间接引用的对象都不会被回收
     *
     */
    class LocalVariables{

        /**
         * slot 的理解
         *   局部变量表 最基本的存储单元是slot 变量槽
         *   局部变量表中存放编译期可知的各种基本数据类型(8) 引用类型(reference) returnAddress 类型的变量
         *
         *   jvm会为局部变量表中的每一个slot都分配一个访问索引 通过这个索引即可成功访问局部变量表中指定的局部变量值
         *   放一个示例方法呗调用的时候 它的方法参数和方法体内部定义的局部变量将会按照顺序被复制到局部变量表中的每一个slot上
         *
         *   如果访问局部变量表中一个64bit的局部变量值时 只需要使用前一个索引即可
         *
         *   如果当前帧是由构造方法或者示例方法创建时 那么该对象引用的this将会存放在index为0的slot处 其余的参数按照参数表顺序继续排列
         *
         *   slot的重复利用
         *     栈帧中的局部变量表中的槽位是可以重复利用的 如果一个局部变量过了其他作用域 那么在其他作用域之后申明的新的局部变量就很有可能会重复用过期
         *     局部变量的槽位 从而达到节省资源的目的
         *
         *
         */

        /**
         *
         * 变量的分类  按照数据类型分类  1 基本数据类型  2 reference 引用数据类型
         *    成员变量 ： 在使用前都经历过使用初始化的过程
         *           类变量： linking的prepare阶段 给类变量有一个默认赋值--> initial阶段给类变量显示赋值即静态代码块赋值
         *           实例变量：  随着对象的创建  会在堆空间中分配实例变量空间 并进行默认赋值
         *    局部变量：在使用前 必须要进行显式赋值 否则编译不通过
         *
         *
         *
         */






    }




}
