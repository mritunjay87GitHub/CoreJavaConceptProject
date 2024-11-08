package com.mks.learn.concept.thread.callable;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ArithmaticCallableDemo {

    public static void main(String []args) {

        ExecutorService executorService = Executors.newFixedThreadPool(2);

        List<Future<Integer>> futureList = new ArrayList<Future<Integer>>();

        for (int i =1; i <=5; i++) {
            ArithmaticCallable arithmaticCallable = new ArithmaticCallable(i);

            arithmaticCallable.setNumber(i*10);

            Future<Integer> future = executorService.submit(arithmaticCallable);

            futureList.add(future);
        }

        int index = 1;

        for ( Future<Integer> future : futureList) {
            try {
                System.out.println("Result "+index+"====>"+future.get());
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            } catch (ExecutionException e) {
                throw new RuntimeException(e);
            }
            index++;
        }

        ExecutorService executorService1 = Executors.newFixedThreadPool(3);

        List<Future<Integer>> futureList1 = new ArrayList<Future<Integer>>();

        for (int i =1; i <=10; i++) {
            ArithmaticCallable arithmaticCallable = new ArithmaticCallable(i);

            arithmaticCallable.setNumber(i*10);

            Future<Integer> future = executorService1.submit(arithmaticCallable);

            futureList1.add(future);

        }

        int index1 = 1;

        for ( Future<Integer> future : futureList) {
            try {
                System.out.println("Result "+index1+"====>"+future.get());
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            } catch (ExecutionException e) {
                throw new RuntimeException(e);
            }
            index1++;
        }

        executorService.shutdown();
        executorService1.shutdown();

    }
}
