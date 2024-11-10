package com.mks.learn.concept.thread.sync;

public class ThreadSynchrozationDemo {

    public static void main(String []args) {

        MyOwnThread myOwnThread1 = new MyOwnThread("Thread#1 :");
        MyOwnThread myOwnThread2 = new MyOwnThread("Thread#2 :");

        myOwnThread1.start();
        myOwnThread2.start();

        boolean isMyOwnThreadOneIsAlive = true;
        boolean isMyOwnThreadTwoIsAlive = true;

        do {
            if (isMyOwnThreadOneIsAlive && !myOwnThread1.isAlive()) {
                isMyOwnThreadOneIsAlive = false;
                System.out.println("myOwnThread1 is dead.");
            }

            if (isMyOwnThreadTwoIsAlive && !myOwnThread2.isAlive()) {
                isMyOwnThreadTwoIsAlive = false;
                System.out.println("myOwnThread2 is dead.");
            }
        } while (isMyOwnThreadOneIsAlive || isMyOwnThreadTwoIsAlive);

    }

}


