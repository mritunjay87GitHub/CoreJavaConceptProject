package com.mks.learn.concept.thread.callable.addnumber;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class AddNumberByTwoThread {

    public static void main(String []args) {
        ExecutorService executorService = Executors.newFixedThreadPool(2);

        Future<Integer> future1 = executorService.submit(new AddOddNumberCallable(100));
        Future<Integer> future2 = executorService.submit(new AddEvenNumberCallable(100));

        try {
            int oddSum = future1.get();
            int evenSum = future2.get();

            System.out.println("Odd Number Sum = "+oddSum);
            System.out.println("Even Number Sum = "+evenSum);
            System.out.println("Total Sum = "+ (oddSum+evenSum));
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        }

    }

}
