package com.mks.learn.concept.thread.callable.addnumber;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;
import java.util.stream.Collectors;

public class AddNumber implements Callable<Integer> {

    private static int number = 98;

    private int endNumber;
    private int startNumber;

    public AddNumber(int startNumber, int endNumber) {
        this.endNumber = endNumber;
        this.startNumber = startNumber;
    }

    @Override
    public Integer call() throws Exception {
        System.out.println("From Number: "+startNumber+" To Number: "+ endNumber+" is adding on "+Thread.currentThread().getName());
        int sum = 0;
        for (int j = startNumber; j <= endNumber; j++) {
            sum = sum + j;
        }
        return sum;
    }

    public static void main(String []args) {
        //3-Thread will be created on pool dynamically
        ExecutorService executorService = Executors.newFixedThreadPool(3);
        //ExecutorService executorService = Executors.newFixedThreadPool(1, ThreadFactory.class);

        int task = 4; // 4 task execute on 3 thread.

        int addPerTask = number/4;
        int remainingNumber = number%4;
        System.out.println("Remaining===>"+remainingNumber);
        int nextNumber = addPerTask;
        int previousNumber = 1;

        List<Future<Integer>> futureList = new ArrayList<>();

        for (int i = 1; i <= task; i++) {
            if (i == task) {
                nextNumber = addPerTask*i + remainingNumber;
            } else {
                nextNumber = addPerTask*i;
            }
            AddNumber addNumber = new AddNumber(previousNumber, nextNumber);
            Future<Integer> future = executorService.submit(addNumber);
            previousNumber = nextNumber+1;
            futureList.add(future);
        }

        Integer totalSum = futureList.stream().collect(Collectors.summingInt(i -> {
           //int sum = 0;
            try {
               // sum = sum + i.get();
                return i.get();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            } catch (ExecutionException e) {
                throw new RuntimeException(e);
            }
           // return sum;
        }));

        System.out.println("Total Sum ==>"+totalSum);

        executorService.shutdown();
    }
}
