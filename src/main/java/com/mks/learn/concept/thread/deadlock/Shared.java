package com.mks.learn.concept.thread.deadlock;

/**
 * Deadlock in java is a condition which occurs when two or more threads
 * get blocked waiting for each other for an infinite period of time to
 * release the resources(Locks) they hold. Deadlock is the common
 * problem in multithreaded programming which can completely stops the
 * execution of an application.
 */
public class Shared {

    synchronized void methodOne(Shared shared) {

        Thread thread1 = Thread.currentThread();

        System.out.println(thread1.getName() + " is executiong methodOne...");
        System.out.println(thread1.getName() + " is calling methodTwo...");

        shared.methodTwo(this);

        System.out.println(thread1.getName() + " is finished executing methodOne...");

    }

    synchronized void methodTwo(Shared shared) {

        Thread thread2 = Thread.currentThread();

        System.out.println(thread2.getName() + " is executiong methodTwo...");
        System.out.println(thread2.getName() + " is calling methodOne...");

        shared.methodOne(this);

        System.out.println(thread2.getName() + " is finished executing methodTwo...");

    }

}
