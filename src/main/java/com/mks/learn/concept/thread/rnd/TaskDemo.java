package com.mks.learn.concept.thread.rnd;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class TaskDemo {

    public static void main(String args[]) {

        Runnable runnable1 = new Task("Task#1");
        Runnable runnable2 = new Task("Task#2");
        Runnable runnable3 = new Task("Task#3");
        Runnable runnable4 = new Task("Task#4");
        Runnable runnable5 = new Task("Task#5");

        ExecutorService executorService = Executors.newFixedThreadPool(3);

        executorService.execute(runnable1);
        executorService.execute(runnable2);
        executorService.execute(runnable3);
        executorService.execute(runnable4);
        executorService.execute(runnable5);

        executorService.shutdown();

    }
}
