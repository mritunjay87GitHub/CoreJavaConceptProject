package com.mks.learn.concept.thread.async;

public class SimProvisionServiceImpl implements SimProvisionService {
    @Override
    public long allocateSimCard() {
        System.out.println("Performing Allocate Sim Card Asynchronous Task");
        String str = "";
        long startTime = System.currentTimeMillis();
        for (int i = 0; i <= 300000; i++) {
            str+=i;
        }
        long endTime = System.currentTimeMillis();
        return (endTime - startTime)/1000;
    }

    @Override
    public long bssUpdate() {
        System.out.println("Performing Allocate Sim Card Asynchronous Task");
        String str = "";
        long startTime = System.currentTimeMillis();
        for (int i = 0; i <= 100000; i++) {
            str+=i;
        }
        long endTime = System.currentTimeMillis();
        return (endTime - startTime)/1000;
    }
}
