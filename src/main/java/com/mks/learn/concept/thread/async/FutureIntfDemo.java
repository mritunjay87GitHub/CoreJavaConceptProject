package com.mks.learn.concept.thread.async;

import java.util.concurrent.*;

public class FutureIntfDemo {

    private static final ExecutorService EXECUTOR_SERVICE = Executors.newFixedThreadPool(3);
    public static void main(String []args) throws ExecutionException, InterruptedException {
        int key = 2;
        switch (key) {
            case 1 :
                Future<String> area = calculation(100);
                System.out.println("Proceed your work..."+area.get());
                break;
            case 2 :
                new FutureIntfDemo().factorialCalculation();
                break;
            case 3 :
                break;
        }
    }

    private static Future<String> calculation(int input) {
      System.out.println("Start Calcualtion....");
      Future<String> future = null;

      try {
          future = EXECUTOR_SERVICE.submit( () -> {
              String result = "Failed";
               for (int i = 1; i <= input; i++) {
                   System.out.println(i);

                   if (i == 100) {
                       EXECUTOR_SERVICE.shutdown();
                       result  = "Shutdown";
                       System.out.println("isShutdown...."+ EXECUTOR_SERVICE.isShutdown());
                   } else {
                       result = "Success";
                   }
               }

              return result;
          });
      } catch (Exception exception) {
          exception.printStackTrace();
      }
        EXECUTOR_SERVICE.shutdown();
      return future;
    }

    private void factorialCalculation() throws InterruptedException, ExecutionException {
        FactorialCalculation task = new FactorialCalculation(10);
        System.out.println("Task Submitting..........");
        Future<Long> future = EXECUTOR_SERVICE.submit(task);
        System.out.println("Task Submitted..........");

        while (!future.isDone()) {
            System.out.println("Task is not complited yet..........");
            Thread.sleep(1); // Sleep for 1 ms before checking again
        }

        System.out.println("Task is complited Let's check result..........");

        long result = future.get();

        System.out.println("Factorial Result is : "+result);
        EXECUTOR_SERVICE.shutdown();
    }

    private class FactorialCalculation implements Callable {

        private final int number;

        public FactorialCalculation(int number) {
            this.number = number;
        }

        @Override
        public Object call() throws Exception {

            long output = 0;

            output = factorial(number);
            return output;
        }

        private long factorial(int number) throws InterruptedException {
            if (number <= 0) {
                throw new IllegalArgumentException("Number must be greater than equal to zero");
            }

            long result = 1;

            while (number > 0) {
                Thread.sleep(1); // Adding delay for example.
                result = result*number;
                number--;
            }
            return result;
        }
    }
}
