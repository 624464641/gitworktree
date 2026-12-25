package com.xh.xhlearn.threads;



import java.util.concurrent.atomic.AtomicBoolean;

/**
 * 多线程竞争锁时 会引起上下文切换 所以多线程处理数据时 可以用一些办法避免使用锁 如何将数据的id
 */
public class ConcurrencyTest {


    private static final long count = 500_000_000L;

    public static void main(String[] args) throws InterruptedException {
        concurrency();
        serial();

        Thread.sleep(5 * 10000);




//        boolean b = unsafe.compareAndSetInt(this, 1,0, 1);



    }


    private static void concurrency(){
        long start = System.currentTimeMillis();
        Thread thread = new Thread(new Runnable() {
            @Override
            public void run() {
                int a = 0;
                for (int i = 0; i < count; i++) {
                    a += 5;
                }
            }
        });
        thread.start();
        int b = 0;

        for (int i = 0; i < count; i++) {
            b --;
        }
        // 线程运行的时间差
       long time =  System.currentTimeMillis() - start;
        try {
            thread.join();
        }catch (InterruptedException e){
            e.printStackTrace();
        }
        System.out.println("concurrency :" + time+"ms,b="+b);
    }

    private static void serial(){
        long start = System.currentTimeMillis();
        int a = 0;
        for (long i = 0; i < count; i++) {
            a += 5;
        }
        int b = 0;
        for (long i = 0; i < count; i++) {
            b--;
        }
        long time = System.currentTimeMillis() - start;
        System.out.println("serial:" + time+"ms,b="+b+",a="+a);
    }





}
