package com.mks.learn.concept.thread.multithread;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class MultiThtreadDemo extends Thread{

    public boolean running = false;
    public  static long threadId = 0l;

    public MultiThtreadDemo() throws InterruptedException {
        MultiThtreadDemo multiThtreadDemo = new MultiThtreadDemo();
        multiThtreadDemo.start();
        multiThtreadDemo.join();
    }
    public static void main(String []args) throws InterruptedException {

        List<MultiThtreadDemo> multiThtreadDemoList = new ArrayList<>();
        threadId = Thread.currentThread().getId();

        System.out.println("Main Thread id is : "+threadId);

        Date start = new Date();

        System.out.println("Thread is ready to start.....");

        /**
         * Start 5 workers
         */

        int count = 1;

        for (int i = 0; i < 5; i++) {
            multiThtreadDemoList.add(new MultiThtreadDemo());
        }

        /**
         * We must forced the main thread to wait for all the workers to finish
         * their work before we check to see how long it took complete.
         */

        Date end = new Date();

        long diff = end.getTime() - start.getTime();

        System.out.println("This whole process took : "+ diff/1000 + " seconds");

    }

    @Override
    public void run() {
        this.running = true;
        long threadId = Thread.currentThread().getId();

        try {
            System.out.println("Work "+threadId+" is currently running on separate thread");
            /**
             * This will pause the spawned thread for 5 seconds.
             * sleep() method throws an InterruptedException , so must have to handle this.
             */
            Thread.sleep(5000);
        } catch (InterruptedException interruptedException) {
            interruptedException.printStackTrace();
        }
        this.running = false;
    }
}
