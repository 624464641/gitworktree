package com.xh.xhlearn.threads;

/**
 * volatile是轻量级的synchronized 它在多处理器开发中保证了共享变量的可见性
 */
public class VolatileTest {


    private volatile Integer count = 100;

    public static void main(String[] args) {
        VolatileTest volatileTest = new VolatileTest();
        volatileTest.pick();
    }

    private void  pick(){
        new Thread(()->{

            while (true){
                if(count>0){
                    System.out.println(Thread.currentThread().getName() +count );
                    count--;
                }else {
                    break;
                }
            }
        } , "A").start();
        new Thread(()->{
            while (true){
                if(count>0){
                    System.out.println(Thread.currentThread().getName() +count );
                    count--;
                }else {
                    break;
                }
            }
        } , "B").start();
    }
}
