package org.example.concreteObserver;

import org.example.concreteSubject.Player;
import org.example.interfaces.Observer;

public class SoundManager implements Observer {
    @Override
    public void healthChanged(Player player) {
        System.out.println("[SoundManager] Playing sound effect for health = " + player.getHealth() + "\n");
    }

    @Override
    public void onDeath(Player player) {
        System.out.println("[SoundManager] Playing sound effect for death " + player.getName());
    }
}
