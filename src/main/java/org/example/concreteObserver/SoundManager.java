package org.example.concreteObserver;

import org.example.interfaces.Observer;

public class SoundManager implements Observer {
    @Override
    public void healthChanged(int health) {
        System.out.println("[SoundManager] Playing sound effect for health = " + health + "\n");
    }
}
