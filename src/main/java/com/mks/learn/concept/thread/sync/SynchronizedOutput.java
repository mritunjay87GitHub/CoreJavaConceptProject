package com.mks.learn.concept.thread.sync;

public class SynchronizedOutput {

    public static synchronized void displayList(String name, String []ars)  {
        for (int i=0; i < ars.length; i++) {
            MyOwnThread myOwnThread = (MyOwnThread) Thread.currentThread();
            myOwnThread.randomWait();
            System.out.println(name + ars[i]);
        }
    }

}
