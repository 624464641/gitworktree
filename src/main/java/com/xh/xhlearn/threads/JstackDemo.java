package com.xh.xhlearn.threads;

import java.util.concurrent.locks.LockSupport;

public class JstackDemo {

    private static final Object lock = new Object();
    private static final Object waitLock = new Object();

    public static void main(String[] args) throws Exception {
        // 1. RUNNABLE：一直跑，占 CPU
        Thread running = new Thread(() -> {
            long sum = 0;
            while (true) {
                sum += 1;
            }
        }, "MyRunningThread");

        // 2. TIMED_WAITING (sleeping)：睡 10 分钟
        Thread sleeping = new Thread(() -> {
            try {
                Thread.sleep(600_000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }, "MySleepingThread");

        // 3. WAITING (parking)：无限 park
        Thread parking = new Thread(() -> {
            LockSupport.park();
        }, "MyParkingThread");

        // 4. TIMED_WAITING (parking)：限时 park
        Thread timedParking = new Thread(() -> {
            LockSupport.parkNanos(600_000_000_000L);
        }, "MyTimedParkingThread");

        // 5. WAITING (on object monitor)：wait 不设超时
        Thread waiting = new Thread(() -> {
            synchronized (waitLock) {
                try {
                    waitLock.wait();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }, "MyWaitingThread");

        // 6. BLOCKED：抢一把被占住的锁
        Thread blocked = new Thread(() -> {
            synchronized (lock) {
                // 主线程先占住 lock，这里会阻塞
            }
        }, "MyBlockedThread");

        // 7. TIMED_WAITING (on object monitor)：带超时的 wait
        Thread timedWaiting = new Thread(() -> {
            synchronized (waitLock) {
                try {
                    waitLock.wait(600_000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }, "MyTimedWaitingThread");

        // 启动顺序有讲究：先让 blocked 抢锁失败，再让主线程占锁
        blocked.start();
        Thread.sleep(100);   // 确保 blocked 已经进入 BLOCKED
        synchronized (lock) {
            // 主线程一直占着 lock
            running.start();
            sleeping.start();
            parking.start();
            timedParking.start();
            waiting.start();
            timedWaiting.start();

            // 主线程自己睡 10 分钟，给足你 jstack 的时间
            Thread.sleep(600_000);
        }
    }
}