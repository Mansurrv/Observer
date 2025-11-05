package org.example.concreteObserver;

import org.example.interfaces.Observer;

public class HealthBar implements Observer {
    @Override
    public void healthChanged(int health) {
        System.out.println("[HealthBar] Updating UI: Player health = " + health);
    }
}
