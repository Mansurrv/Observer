package org.example.interfaces;

import org.example.concreteSubject.Player;

public interface Observer {
    void healthChanged(Player player);
    void onDeath(Player player);
}