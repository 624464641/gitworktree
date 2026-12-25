package com.xh.xhlearn.jvm.heap;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 *
 *
 *
 */
public class HeapInstanceTest {


    byte[] buffer = new byte[new Random().nextInt(1024*1024)];

    public static void main(String[] args) {
        List<HeapInstanceTest> list = new ArrayList<>();
        while (true){
            list.add(new HeapInstanceTest());
            try {
                Thread.sleep(20);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
