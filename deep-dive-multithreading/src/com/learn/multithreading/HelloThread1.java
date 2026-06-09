package com.learn.multithreading;

public class HelloThread1 implements Runnable {

    @Override
    public void run() {
        System.out.println("Hello from Thread1 Class" +
                " Which implements Runnable");
    }
}
