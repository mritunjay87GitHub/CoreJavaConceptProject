package com.mks.learn.concept.thread.poc;

public class Account {

    int balance = 5000;

    public void withdraw(int amount) {
        balance-=amount;
    }

    public int getBalance() {
        return balance;
    }
}
