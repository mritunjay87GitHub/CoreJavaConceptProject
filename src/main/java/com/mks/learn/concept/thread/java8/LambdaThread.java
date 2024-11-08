package com.mks.learn.concept.thread.java8;

public class LambdaThread {

    public static void main(String []args) {

        //Implementing Runnable using anonymous class(Old way)
        Runnable runnable1 = new Runnable() {
            @Override
            public void run() {
                System.out.println("Anonymous Class Thread Name ==>"+Thread.currentThread().getName());
            }
        };

        Thread thread1 = new Thread(runnable1);

        //Implementing Runnable using Lambda expression

        Runnable runnable2 = () -> {
            System.out.println("Lambda Expression Thread Name ==>"+Thread.currentThread().getName());
        };

        Thread thread2 = new Thread(runnable2);

        thread1.start();
        thread2.start();

    }
}
