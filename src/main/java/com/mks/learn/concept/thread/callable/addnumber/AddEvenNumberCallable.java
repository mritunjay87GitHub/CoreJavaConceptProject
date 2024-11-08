package com.mks.learn.concept.thread.callable.addnumber;

import java.util.concurrent.Callable;

public class AddEvenNumberCallable implements Callable<Integer> {

    private  int number;
    int evenNumberSum = 0;
    private int counter = 1;

    public AddEvenNumberCallable(int number) {
        this.number = number;
    }

    @Override
    public Integer call() throws Exception {

        while (counter <= 100) {
            evenNumberSum = evenNumberSum + counter;
            counter = counter + 2;
        }

        return evenNumberSum;
    }
}

