package com.mks.learn.concept.thread.rnd;

/**
 *
 * The runnable class is used to perform multi-thread programming, especially in
 * server-side as a server may be getting several requests from different
 * clients. To tackle this in a fast and resource-efficient way, we use
 * multi-thread programming.
 *
 * Disadvantage of Runnable Interface
 *
 * 1. Cann't return result : Runnable cannot return the result of computation which means that
 * main thread does not have any idea when thread execution is completed and if we want
 *to perform some action of the result of we can not do that.
 * 2. Can't throw checked Exception
 *
 * To Overcome on this issue a Callable interface was introduced in Java 1.5 to
 * address the above two limitations of the Runnable interface
 *
 * Read more:
 * https://javarevisited.blogspot.com/2016/08/useful-difference-between-callable-and-Runnable-in-Java.html#ixzz75gB6Bl2q
 */
public class RunnableDemo {

    public static void main(String args[]) {
        annonymousDemo();
    }

    private static void annonymousDemo() {
        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                System.out.println("Task#1 is Running");
            }
        };

        Thread thread = new Thread(runnable);

        thread.start();
    }
}
