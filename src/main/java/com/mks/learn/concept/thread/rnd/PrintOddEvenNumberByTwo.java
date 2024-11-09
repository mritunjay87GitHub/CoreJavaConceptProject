package com.mks.learn.concept.thread.rnd;

public class PrintOddEvenNumberByTwo implements Runnable{

    private volatile static int n = 1;

    @Override
    public void run() {
        printNumber(10);
    }

    public static void main(String args[]) {
        Thread thread1 = new Thread(new PrintOddEvenNumberByTwo());
        Thread thread2 = new Thread(new PrintOddEvenNumberByTwo());

        thread1.start();
        thread2.start();
    }

    private synchronized void printNumber(int i) {
        while (n < 10) {
           if(n%2 == 0) {
               try {
                   wait();
               } catch (InterruptedException e) {
                   throw new RuntimeException(e);
               }
               System.out.println("Eeven : "+ n);
               notifyAll();
           } else {
               try {
                   wait();
               } catch (InterruptedException e) {
                   throw new RuntimeException(e);
               }
               System.out.println("Odd : "+ n);
               notifyAll();
           }
        }

        n++;
    }
}
