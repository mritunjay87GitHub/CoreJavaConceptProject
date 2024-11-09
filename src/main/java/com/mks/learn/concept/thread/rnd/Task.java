package com.mks.learn.concept.thread.rnd;

import java.time.LocalDateTime;

public class Task implements Runnable{

    private String taskName;

    public Task(String taskName) {
        this.taskName = taskName;
    }

    @Override
    public void run() {
        for (int i=0; i < 5; i++) {
            if (i == 0) {
                System.out.println(LocalDateTime.now() + " : "   + taskName + " Starting....");
            } else {
                System.out.println(LocalDateTime.now() + " : "   + taskName + " Running....");
            }
        }

        System.out.println(taskName + " Completed....");
    }
}
