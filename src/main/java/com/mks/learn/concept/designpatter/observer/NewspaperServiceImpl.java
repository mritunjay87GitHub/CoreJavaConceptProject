package com.mks.learn.concept.designpatter.observer;

public class NewspaperServiceImpl implements ObserverService {
    @Override
    public void updateInterestRate(final float interest) {
        System.out.println("NewspaperServiceImpl >>> Interest rate updated , new interest rate would be : " + interest);
    }
}
