package com.mks.learn.concept.thread.deadlock;

public class SharedDeadLockControlller {
    public static void main(String []args) {

        final Shared shared1 = new Shared();
        final Shared shared2 = new Shared();

        Thread thread1 = new Thread() {
            @Override
            public void run() {
                shared1.methodOne(shared2);
            }
        };

        Thread thread2 = new Thread() {
            @Override
            public void run() {
                shared2.methodTwo(shared1);
            }
        };

        thread1.start();
        thread2.start();
    }
}
