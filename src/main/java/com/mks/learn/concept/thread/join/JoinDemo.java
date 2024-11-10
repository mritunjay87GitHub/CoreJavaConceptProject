package com.mks.learn.concept.thread.join;

import java.util.ArrayList;
import java.util.List;

public class JoinDemo {

    public static List<String> names = new ArrayList<>();


    public static void main(String []args) {
        List<SampleJoinThread> list = new ArrayList<>();

        for (int i=0; i<5; i++) {
            SampleJoinThread thread = new SampleJoinThread();
            list.add(thread);
            thread.start();
        }

        for (SampleJoinThread joinThread: list ) {
            try {
                System.out.println("=>"+joinThread);
                joinThread.join();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

}
