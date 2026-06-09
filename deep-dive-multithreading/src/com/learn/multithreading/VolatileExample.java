package com.learn.multithreading;

public class VolatileExample {

    public static void main(String[] args) throws InterruptedException {
        SharedBooleanResource sharedBooleanResource = new SharedBooleanResource();
        Thread workerThread = new Thread(sharedBooleanResource::doWork);

        Thread stoppedThread = new Thread(() -> {
            try {
                Thread.sleep(3000);
                sharedBooleanResource.setStopFlag();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
        workerThread.start();
        stoppedThread.start();
        workerThread.join();
        stoppedThread.join();
    }

}
