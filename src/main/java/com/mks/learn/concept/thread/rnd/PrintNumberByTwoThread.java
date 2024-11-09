package com.mks.learn.concept.thread.rnd;

public class PrintNumberByTwoThread implements Runnable{

    int maxNumber;
    boolean isEven = false;
    boolean isOdd = false;
    PrintNumberByTwoThread printNumberByTwoThread;

    public PrintNumberByTwoThread(int maxNumber, boolean isEven, PrintNumberByTwoThread printNumberByTwoThread) {
        this.maxNumber = maxNumber;
        this.isEven = isEven;
        this.isOdd = isOdd;
        this.printNumberByTwoThread = printNumberByTwoThread;
    }

    public PrintNumberByTwoThread() {

    }

    public static void main(String args[]) {
        PrintNumberByTwoThread printNumberByTwoThread = new PrintNumberByTwoThread();

        Thread thread1 = new Thread(new PrintNumberByTwoThread(10,false, printNumberByTwoThread));
        Thread thread2 = new Thread(new PrintNumberByTwoThread(10,true, printNumberByTwoThread));

        thread1.setName("Thread#1-");
        thread2.setName("Thread#2-");

        thread1.start();
        thread2.start();
    }

    @Override
    public void run() {

        int number = isEven ? 2 : 1;
        while (number <=maxNumber) {
            if (isEven) {
                printNumberByTwoThread.printEvenNumber(number);
            } else {
                printNumberByTwoThread.printOddNumber(number);
            }

            number+=2;
        }
    }

    private synchronized void printEvenNumber(int number) { // Remove the synchronized and see the exception
        if (!isOdd) {
            try {
                wait();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

        System.out.println(Thread.currentThread().getName() + " "+number);
        isOdd = false;
        notifyAll();
    }
    private synchronized void printOddNumber(int number) { // Remove the synchronized and see the exception
        if (isOdd) {
            try {
                wait();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

        System.out.println(Thread.currentThread().getName() + " "+number);
        isOdd = true;
        notifyAll();
    }
}
