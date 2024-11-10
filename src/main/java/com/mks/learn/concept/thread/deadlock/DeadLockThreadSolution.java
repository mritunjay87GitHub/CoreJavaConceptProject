package com.mks.learn.concept.thread.deadlock;

public class DeadLockThreadSolution {


        public static Object lock1 = new Object();
        public static Object lock2 = new Object();
        public static void main(String []args) {
        StatcInnerThread1 thread1 = new StatcInnerThread1();
        StatcInnerThread2 thread2 = new StatcInnerThread2();

        thread1.start();
        thread2.start();
    }

        private static class StatcInnerThread1 extends Thread {
            @Override
            public void run() {
                synchronized (lock1) {
                    System.out.println("Thread 1 : Holding for lock 1 ...");

                    try {
                        Thread.sleep(10);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    System.out.println("Thread 1 : Waiting for lock 2 ...");
                    synchronized (lock2) {
                        System.out.println("Thread 1 : Holding lock 1 & 2...");
                    }
                }
            }
        }

        private static class StatcInnerThread2 extends Thread {
            @Override
            public void run() {
                synchronized (lock1) {
                    System.out.println("Thread 2 : Holding lock 2 ...");

                    try {
                        Thread.sleep(10);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    System.out.println("Thread 2 : Waiting lock 1 ...");
                    synchronized (lock2) {
                        System.out.println("Thread 2 : Holding lock 1 & 2...");
                    }
                }
            }
        }

}
