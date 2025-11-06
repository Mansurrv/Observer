package org.example.concreteObserver;

import org.example.concreteSubject.Player;
import org.example.interfaces.Observer;

public class Enemy implements Observer {
    @Override
    public void healthChanged(Player player) {
        System.out.println("[Enemy] I observe " +
                player.getName() + ". Player health changed to = " + player.getHealth() + ". Adjusting strategy...");
    }

    @Override
    public void onDeath(Player player) {
        System.out.println("[Enemy] Player " + player.getName() +
                " has been death. Victory!");
    }
}
