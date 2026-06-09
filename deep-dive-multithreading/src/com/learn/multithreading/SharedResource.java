package com.learn.multithreading;

public class SharedResource {

    private int data;
    private boolean isEmpty = true;

    synchronized void produce(int value) {
        while (!isEmpty) {
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        data = value;
        isEmpty = false;
        System.out.println("Produced: " + value);
        notify();
    }

    synchronized int consume() {
        while (isEmpty) {
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        int consumedData = data;
        isEmpty = true;
        System.out.println("Consumed: " + data);
        notify();
        return consumedData;
    }

}
