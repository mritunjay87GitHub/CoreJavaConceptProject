package com.mks.learn.concept.thread.sync;

public class MyOwnThread extends Thread{

    static String message[] = {"Java","is","hot","autometic","and","invigorating"};

    public MyOwnThread(String id) {
        super(id);
    }

    @Override
    public void run() {
      SynchronizedOutput.displayList(getName(), message);
    }

    void randomWait() {
        try {
            sleep((long) (3000*Math.random()));
        } catch (InterruptedException interruptedException) {
            interruptedException.printStackTrace();
        }
    }
}
