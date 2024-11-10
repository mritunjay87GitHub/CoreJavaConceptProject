package com.mks.learn.concept.thread.join;

public class SampleJoinThread extends Thread {

    @Override
    public void run() {
        for (int i=0; i<10; i++) {
            try {
                Thread.sleep(4);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            JoinDemo.names.add(getName());
        }
    }

}
