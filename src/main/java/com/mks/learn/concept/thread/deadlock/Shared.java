package com.mks.learn.concept.thread.deadlock;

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
