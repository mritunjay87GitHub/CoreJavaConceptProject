package com.mks.learn.concept.serviceexecutor;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class PrintNumberUsingTwoThread {

    public static void main(String []args) {
        System.out.println("PrintNumberUsingTwoThread");

        ExecutorService executorService = Executors.newFixedThreadPool(2);

        executorService.submit(()->{
            for (int i = 1; i<=10; i++) {
                System.out.println("Thread 1 : " +i);
                try {
                    Thread.sleep(500);
                } catch (Exception exception) {
                    exception.printStackTrace();
                }
                i++;
            }
        });

        executorService.submit(()->{
            for (int i = 2; i<=10; i++) {
                System.out.println("Thread 2 : " +i);
                try {
                    Thread.sleep(500);
                } catch (Exception exception) {
                    exception.printStackTrace();
                }
                i++;
            }
        });

        executorService.shutdown();
    }

}
