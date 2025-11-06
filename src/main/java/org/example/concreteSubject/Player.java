package org.example.concreteSubject;

import org.example.interfaces.Observer;
import org.example.interfaces.Subject;

import java.util.ArrayList;
import java.util.List;

public class Player implements Subject {
    private List<Observer> observers = new ArrayList<>();
    private String name;
    private int health;
    private int level;

    public Player(String name, int level) {
        this.name = name;
        this.level = level;
        this.health = 100;
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public int getLevel() {
        return level;
    }

    public void setHealth(int health) {
        this.health = Math.max(health, 0);
        notifyObservers();
        if (this.health == 0) {
            notifyDeath();
        }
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
            observer.healthChanged(Player.this);
        }
    }

    @Override
    public void notifyDeath() {
        for (Observer observer : observers) {
            observer.onDeath(Player.this);
        }
    }
}
