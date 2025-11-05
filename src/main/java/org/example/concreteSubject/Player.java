package org.example.concreteSubject;

import org.example.interfaces.Observer;
import org.example.interfaces.Subject;

import java.util.ArrayList;
import java.util.List;

public class Player implements Subject {
    private final List<Observer> observers = new ArrayList<>();
    private int health;

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
        notifyObservers();
    }

    @Override
    public void attach(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void detach(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.healthChanged(health);
        }
    }
}
