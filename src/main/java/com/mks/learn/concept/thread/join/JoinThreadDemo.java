package com.mks.learn.concept.thread.join;

/**
 * We can call run() method if we want but then it would behave just like a
 * normal method and we would not be able to take the advantage of
 * multithreading. When the run method gets called though start() method then a
 * new separate thread is being allocated to the execution of run method, so if
 * more than one thread calls start() method that means their run method is
 * being executed by separate threads (these threads run simultaneously).
 */
public class JoinThreadDemo extends Thread implements Runnable{

    @Override
    public void run() {
        for (int i=0; i<=5; i++) {
            System.out.println(i);
        }
    }

    public static void main(String []args) throws InterruptedException {
         Thread thread = new Thread(new JoinThreadDemo());
         System.out.println("Start...");
         thread.start();
         thread.join();
         System.out.println("Complete...");
    }
}
