package com.mks.learn.concept.thread.rnd;

public class StopRunningThread extends Thread{

    private  volatile  boolean flag = true;

    public void stopRunning() {
        flag = false;
    }

    @Override
    public void run() {
        while (flag) {
            System.out.println("Thread is Running....");
        }
        System.out.println("Thread is Stopped....");
    }

    public static void main(String []args) {

        StopRunningThread stopRunningThread = new StopRunningThread();

        stopRunningThread.start();

        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        stopRunningThread.stopRunning();
    }
}
