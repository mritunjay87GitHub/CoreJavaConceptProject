package com.mks.learn.concept.thread.poc;

public class AccountThread implements Runnable{

    Account account = new Account();
    public AccountThread() {
        Thread thread1 = new Thread(this,"Aadhya");
        Thread thread2= new Thread(this,"Atishay");

        thread1.start();
        thread2.start();
    }

    @Override
    public void run() {
        for (int i=1; i<=5; i++) {
            makeWithdrawal(900);
            if (account.getBalance() < 0) {
                System.out.println("Amount has been overdrawn....");
            }

        }
    }

    synchronized public void makeWithdrawal(int amount) {
        if (account.getBalance() > amount) {
            System.out.println("Total Account Balance Avaialable : "+ account.getBalance());

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            account.withdraw(amount);

            System.out.println(Thread.currentThread().getName() +" is complete withdraw of amount "+ amount);
        } else {
            System.out.println("Not found for : "+ Thread.currentThread().getName());
        }
    }
}
