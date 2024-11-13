package com.mks.learn.concept.designpatter.observer;

public class InternateServiceImpl implements ObserverService {
    @Override
    public void updateInterestRate(final float interest) {
        System.out.println("InternateServiceImpl >>> Interest rate updated , new interest rate would be : "+interest);
    }
}
