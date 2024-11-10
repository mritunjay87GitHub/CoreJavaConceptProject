package com.mks.learn.concept.thread.rnd;

public class PriorityThreadDemo extends Thread{

    @Override
    public void run() {
        System.out.println("Run...");

        for (int i = 1; i <= 5; i++) {
            System.out.println(i);

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public static void main(String []args) throws InterruptedException {

        PriorityThreadDemo priorityThreadDemo1 = new PriorityThreadDemo();
        PriorityThreadDemo priorityThreadDemo2 = new PriorityThreadDemo();

        priorityThreadDemo1.start();

        synchronized (priorityThreadDemo1) {
            priorityThreadDemo1.wait(1000);
        }

        priorityThreadDemo1.setPriority(MIN_PRIORITY);

        priorityThreadDemo2.start();
        //priorityThreadDemo2.start();
    }
}
