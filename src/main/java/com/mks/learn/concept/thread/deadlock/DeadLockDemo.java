package com.mks.learn.concept.thread.deadlock;

import java.lang.management.ManagementFactory;
import java.lang.management.ThreadInfo;
import java.lang.management.ThreadMXBean;
import java.util.concurrent.TimeUnit;

public class DeadLockDemo {

    public static void main(String []args) {
       deadLockCheck();
    }

    private static void deadLockCheck() {

        final Object lock1 = new Object();
        final Object lock2 = new Object();

        Thread thread1 = new Thread(new Runnable() {
            @Override
            public void run() {
                synchronized (lock1) {
                    System.out.println("Thread One Acquired lock 1");
                    try {
                        TimeUnit.MILLISECONDS.sleep(50);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }

                    synchronized (lock2) {
                        System.out.println("Thread One Acquired lock 2");
                    }
                }
            }
        });

        thread1.start();

        Thread thread2 = new Thread(new Runnable() {
            @Override
            public void run() {
                synchronized (lock2) {
                    System.out.println("Thread Two Acquired lock 2");
                    try {
                        TimeUnit.MILLISECONDS.sleep(50);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }

                    synchronized (lock1) {
                        System.out.println("Thread Two Acquired lock 1");
                    }
                }
            }
        });

        thread2.start();

        /**
         * Wait a little for the thread to dead lock
         */
        try {
            TimeUnit.MILLISECONDS.sleep(100);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        deleteDeadLock();

    }

    private static void deleteDeadLock() {
        ThreadMXBean threadMXBean = ManagementFactory.getThreadMXBean();
        long []threadIds = threadMXBean.findMonitorDeadlockedThreads();
        int deadLockThread = (threadIds != null) ? threadIds.length : 0;

        System.out.println("Number of deadlock thread=="+deadLockThread);

        ThreadInfo []theadInfos = threadMXBean.getThreadInfo(threadIds);

        for (ThreadInfo threadInfo : theadInfos ) {
            System.out.println(threadInfo);
        }

        System.out.println("getDaemonThreadCount =="+threadMXBean.getDaemonThreadCount());
        System.out.println("All Thread Length=="+threadMXBean.getAllThreadIds().length);
    }
}
