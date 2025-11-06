package org.example.interfaces;

public interface Subject {
    void attach(Observer observer);
    void detach(Observer observer);
    void notifyObservers();
    void notifyDeath();
}
