package com.xh.xhlearn.jvm;

/**
 * jvm的程序技术寄存器 program counter register register的命名源于cpu的寄存器 寄存器存储指令的现场信息
 * cpu只有把数据装载到寄存器才能够运行
 *
 * 这里 并非是广义上所指的物理寄存器 或许将其翻译为pc寄存器 或指令计数器 会更加贴切 也为程序钩子 并且也不容易引起一些不必要的误会
 * jvm的pv寄存器是对物理pc寄存器的一种抽象模拟
 *
 *
 * pc寄存器用来存储指向吓一跳之类的地址 也即将要执行的指令代码 由执行引擎读取下一条指令
 *
 * 它是程序控制流的指示器 分支 循环 跳转 异常处理 线程恢复等基础功能 都需要依赖这个计数器来完成
 *
 * 字节码解释器工作时就是通过改变这个计数器的值来选取下一条需要执行的字节码执行
 *
 * 它是唯一一个java虚拟机规范中没有规定任何的outmemoryerror情况的区域
 *
 *  Code:
 *       stack=2, locals=4, args_size=1
 *          0: bipush        10
 *          2: istore_1
 *          3: bipush        20
 *          5: istore_2
 *          6: iload_1
 *          7: iload_2
 *          8: iadd
 *          9: istore_3
 *         10: return
 * 0 2 3 5 这些就是指令地址 也叫偏移地址
 *
 * pc 寄存器为什么会被设定为线程私有？
 *  多线程在一定特定的时间段内只会执行其中某一个线程的方法 cpu会不停的做任务切换 这边必然导致经常中断或者恢复
 *  如何保证分毫无差 为了能后准确的记录哥哥线程正在执行的当前字节码指令地址 最好的办法自然是为了每一个线程都分配一个pc寄存器
 *  这样一来各个线程之间便可以进行独立计算 从而不会出现相互干扰的情况
 *  由于cpu时间
 *
 *
 *
 *  cpu时间片 即cpu分配给每个程序的时间 每个线程被分配一个时间段 乘坐它的时间片
 *  在宏观上 我们可以同时打开多个应用程序 每个程序并行 同时运行
 *  在微观上 由于一个cpu 一次只能处理程序要求的一部分   如何处理公平 一种方法就是引入时间片 每个程序轮流执行
 *
 *
 */
public class ProgramCounterRegister {
    public static void main(String[] args) {
        int i = 10;
        int j = 20;
        int k = i + j;

        String s = "abc";
        System.out.println(k);
        System.out.println(s);
    }
}
