package com.mks.learn.concept.thread.callable;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class CallableDemo {

    public static void main(String []args) {
        int key = 2;
        switch (key) {
            case 1:
                try {
                    callableImpDemo();
                } catch (ExecutionException e) {
                    throw new RuntimeException(e);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                break;

            case 2:
                myCallableDemo();
                break;
        }

    }

    private static void myCallableDemo() {
        ExecutorService executorService = Executors.newFixedThreadPool(10);

        List<Future<String>> futureList = new ArrayList<Future<String>>();

        Callable<String> callable = new MyCallable();

        for (int i = 0; i < 92; i++) {
            Future<String> future = executorService.submit(callable);

            futureList.add(future);
        }

        for (Future<String> future: futureList) {
            try {
                String threadName = future.get();

                System.out.println(LocalDateTime.now() + ":::"+threadName);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            } catch (ExecutionException e) {
                throw new RuntimeException(e);
            }
        }

        executorService.shutdown();
    }

    private static void callableImpDemo() throws ExecutionException, InterruptedException {
        CallableImp callableImp = new CallableImp();

        FutureTask futureTask = new FutureTask(callableImp);

        Thread thread = new Thread(futureTask);

        thread.start();

        Integer integer = (Integer) futureTask.get();

        System.out.println("Integer=="+integer);
    }
}
