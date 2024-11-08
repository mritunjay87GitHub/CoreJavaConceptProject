package com.mks.learn.concept.thread.callable;

import java.util.concurrent.Callable;

public class ArithmaticCallable implements Callable<Integer> {

    private int number;
    private int taskNumber;

    public ArithmaticCallable(int taskNumber) {
        this.taskNumber = taskNumber;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    @Override
    public Integer call() throws Exception {

        System.out.println("Task "+taskNumber+" Started on thread id:"+ Thread.currentThread().getId()+" and thread name "+Thread.currentThread().getName());
        int result = 0;

        if (number != 0) {
            for (int i = 1; i <= number; i++) {
                result++;
            }
        }
        return result;
    }
}
