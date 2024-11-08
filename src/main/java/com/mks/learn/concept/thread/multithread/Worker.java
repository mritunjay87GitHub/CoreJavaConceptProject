package com.mks.learn.concept.thread.multithread;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Worker implements Runnable {

    public boolean running = false;

    public Worker() {
        Thread thread = new Thread(this);
        thread.start();
    }

    public static void main(String []args) throws InterruptedException {
        List<Worker> workers = new ArrayList<Worker>();

        System.out.println("Currently running on the main thread , " +
                "the id is: "+Thread.currentThread().getId());

        Date start = new Date();

        //Start 5 worker
        int count = 1;

        for (int i = 0; i < 5; i++) {
           workers.add(new Worker());
        }

        /**
         * We must force the main thread to wait for all the workers to finish
         * their work before we check to see how long it took to complete.
         */

        for (Worker worker : workers) {
            while (worker.running) {
                Thread.sleep(1000);
            }
        }

        Date end = new Date();

        long diff = end.getTime() - start.getTime();

        System.out.println("This whole process took: "+ diff/1000 + "Seconds.");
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
