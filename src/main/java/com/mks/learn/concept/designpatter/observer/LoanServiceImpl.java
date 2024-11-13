package com.mks.learn.concept.designpatter.observer;

import java.util.ArrayList;
import java.util.List;

public class LoanServiceImpl implements SubjectService {
    private List<ObserverService> observerList = new ArrayList<>();


    @Override
    public void registerObserver(final ObserverService observer) {
        observerList.add(observer);
    }

    @Override
    public void removeObserver(final ObserverService observer) {
        observerList.remove(observer);
    }

    @Override
    public void notifyObserver(final float interest) {
         observerList.forEach( observer -> {
             System.out.println("Notifying on change in loan interest rate");
             observer.updateInterestRate(interest);
         });
    }
}
