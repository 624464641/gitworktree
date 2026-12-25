package com.xh.xhlearn.jvm.directMemory;

import java.nio.ByteBuffer;

/**
 *
 * 直接内存
 *   不是虚拟机运行时数据区的一部分  也不是java虚拟机规范  中定义的内存区域
 *    直接内存是java堆外的 直接内存系统申请的内存区间
 *    来源 Nio 通过在堆中的directByteBuffer 操作Native内存
 *    通常 访问直接内促的速度优于java堆  即读写性能高
 *       因此 处于性能考虑 读写频繁的场合可能会考虑使用直接内存
 *       java的nio库允许java程序使用直接内存 用于数据缓冲区
 *
 *
 *
 */
public class DirectMemoryTest {

    public static void main(String[] args) {
        ByteBuffer.allocateDirect(1024*1024*1024); // 直接开启本地内存
    }


}
