package com.mks.learn.concept.designpatter.observer;

public interface SubjectService {

    public void registerObserver(ObserverService observer);
    public void removeObserver(ObserverService observer);
    public void notifyObserver(final float interest);
}
