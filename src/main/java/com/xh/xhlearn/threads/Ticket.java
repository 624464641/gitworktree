package com.xh.xhlearn.threads;

import java.lang.management.ManagementFactory;
import java.lang.management.ThreadMXBean;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;

public class Ticket {


    private AtomicInteger count = new AtomicInteger(10000);

    private Object lock = new Object();


    private ReentrantLock reentrantLock = new ReentrantLock();

    public static void main(String[] args) {
        Ticket ticket = new Ticket();
        ThreadMXBean bean = ManagementFactory.getThreadMXBean();

        // 确保线程 CPU 时间测量已开启
        if (bean.isThreadCpuTimeSupported()) {
            bean.setThreadCpuTimeEnabled(true);
        }
        // 用 CountDownLatch 等三个线程都跑完
        CountDownLatch latch = new CountDownLatch(3);
        Thread thread = ticket.startSeller("A", bean, latch);
//        ticket.startSeller("B",bean, latch);
//        ticket.startSeller("C",bean, latch);
        try {
            thread.join();
            latch.await();  // 主线程等待
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        System.out.println("=== 主线程结束 ===");

    }
    private Thread startSeller(String name, ThreadMXBean bean, CountDownLatch latch) {
     Thread thread =  new Thread(()->{

           try {
               while (true){
                   int current  = count.get();
                   if (current <= 0) break;
                   if (count.compareAndSet(current, current - 1)) {
                       System.out.println(name + "抢到的票号" + current);
                   }
               }
           } catch (Exception e) {
               throw new RuntimeException(e);
           }finally {
               // 在线程结束前，获取自己的 CPU 时间
               long cpuTime = bean.getCurrentThreadCpuTime();
               System.out.println(name + " 线程 CPU 时间: " + cpuTime + " ns ("
                       + (cpuTime / 1_000_000) + " ms)");
               latch.countDown();
           }

        } , name);
        thread.start();
        return thread;
    }
}
