package org.example.concreteObserver;

import org.example.interfaces.Observer;

public class Enemy implements Observer {
    @Override
    public void healthChanged(int health) {
        if (health > 0) {
            System.out.println("[Enemy] Player health changed to = " + health + ". Adjusting strategy...");
        }
    }
}
