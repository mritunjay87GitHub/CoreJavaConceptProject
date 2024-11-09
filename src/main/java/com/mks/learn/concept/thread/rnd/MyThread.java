package com.mks.learn.concept.thread.rnd;

public class MyThread implements Runnable{
    @Override
    public void run() {

        for (int i =1; i <= 8; i++) {
            System.out.println(i);

            try {
                Thread.sleep(1000);
            } catch (InterruptedException interruptedException) {
                interruptedException.printStackTrace();
            }
        }

    }

    public static void main(String args[]) {
        Thread thread1 = new Thread(new MyThread());
        Thread thread2 = new Thread(new MyThread());

        thread1.start();
        thread2.start();
    }
}
