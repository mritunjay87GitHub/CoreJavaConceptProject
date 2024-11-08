package com.mks.learn.concept.thread.callable.addnumber;

import java.util.concurrent.Callable;

public class AddOddNumberCallable implements Callable<Integer> {

    private  int number;
    int oddNumberSum = 0;
    private int counter = 1;

    public AddOddNumberCallable(int number) {
        this.number = number;
    }

    @Override
    public Integer call() throws Exception {

        while (counter <= 100) {
            oddNumberSum = oddNumberSum + counter;
            counter = counter + 2;
        }

        return oddNumberSum;
    }
}
