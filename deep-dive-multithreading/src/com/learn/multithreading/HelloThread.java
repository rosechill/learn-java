package com.learn.multithreading;

public class HelloThread extends Thread {

    @Override
    public void run() {
        System.out.println("Hello from Thread Class" +
                " Which extends Thread");
    }
}
