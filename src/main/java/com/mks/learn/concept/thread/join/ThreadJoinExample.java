package com.mks.learn.concept.thread.join;

import com.mks.learn.concept.thread.rnd.MyRunnable;

public class ThreadJoinExample {

    public static void main(String []args) {

        Thread thread1 = new Thread(new MyRunnable(),"Thread-1");
        Thread thread2 = new Thread(new MyRunnable(),"Thread-2");
        Thread thread3 = new Thread(new MyRunnable(),"Thread-3");

        thread1.start();

        try {
            //thread1.join(2000); // Start thread after waiting 2 second or if its dead
            thread1.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        thread2.start();
        //Start second thread only when 1st thread is dead.
        try {
            thread2.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        thread3.start();
        //Lets all thread finish execution before finishing main thread
        try {
            thread1.join();
            thread2.join();
            thread3.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        System.out.println("All Thread are dead , exiting main thread");

    }
}
