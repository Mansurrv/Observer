package org.example.concreteObserver;

import org.example.concreteSubject.Player;
import org.example.interfaces.Observer;

public class HealthBar implements Observer {
    @Override
    public void healthChanged(Player player) {
        System.out.println("[HealthBar] Updating UI: " +
                player.getName() + " has health = " + player.getHealth());
    }

    @Override
    public void onDeath(Player player) {
        System.out.println("[SoundManager] Player " + player.getName() +
                " has been death. Display red!");
    }
}
