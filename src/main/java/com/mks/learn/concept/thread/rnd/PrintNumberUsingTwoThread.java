package com.mks.learn.concept.thread.rnd;

public class PrintNumberUsingTwoThread {

    private static int number = 10;
    private int counter = 1;

    public static void main(String args[]) {
        PrintNumberUsingTwoThread printNumberUsingTwoThread = new PrintNumberUsingTwoThread();

        Runnable runnable1 = () -> printNumberUsingTwoThread.printOddNumber();
        Runnable runnable2 = () -> printNumberUsingTwoThread.printEvenNumber();

        Thread thread1 = new Thread(runnable1);
        Thread thread2 = new Thread(runnable2);

        thread1.setName("Thread#1");
        thread2.setName("Thread#2");

        thread1.start();
        thread2.start();
    }

    private void printOddNumber() {
        synchronized (this) {
            while (counter < number) {
                if (counter % 2 == 0) {
                    try {
                        wait();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
                System.out.println(counter +" Printed By "+Thread.currentThread().getName());
                counter++;
                notify();
            }
        }
    }
    private void printEvenNumber() {
        synchronized (this) {
            while (counter < number) {
                if (counter % 2 == 1) {
                    try {
                        wait();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
                System.out.println(counter +" Printed By "+Thread.currentThread().getName());
                counter++;
                notify();
            }
        }
    }

}
