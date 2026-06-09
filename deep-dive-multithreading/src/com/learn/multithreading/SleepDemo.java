package com.learn.multithreading;

public class SleepDemo {

    public static void main(String[] args) throws InterruptedException {
        long startTime = System.currentTimeMillis();

        for (int i = 0; i < 5; i++) {
            Thread.sleep(1000);
            System.out.println("Helo From main method: " + i);
        }

        long endTime = System.currentTimeMillis();
        System.out.println("Total time taken: " + (endTime - startTime));
    }

}
