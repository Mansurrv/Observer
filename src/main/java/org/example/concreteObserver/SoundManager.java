package org.example.concreteObserver;

import org.example.interfaces.Observer;

public class SoundManager implements Observer {
    @Override
    public void healthChanged(int health) {
        if (health > 0) {
            System.out.println("[SoundManager] Playing sound effect for health = " + health + "\n");
        }else {
            System.out.println("[Game Over] Player health = " + health + ". Try again!\n");
        }
    }
}
