package org.example;

import org.example.concreteObserver.Enemy;
import org.example.concreteObserver.HealthBar;
import org.example.concreteObserver.SoundManager;
import org.example.concreteSubject.Player;

public class Demo {
    public static void main(String[] args) {
        Player player = new Player("Mansur", 12);

        HealthBar healthbar = new HealthBar();
        Enemy enemy = new Enemy();
        SoundManager soundManager = new SoundManager();

        player.attach(healthbar);
        player.attach(enemy);
        player.attach(soundManager);

        player.setHealth(100);
        player.setHealth(90);
        player.setHealth(80);
        player.setHealth(70);
        player.setHealth(60);
        player.setHealth(50);
        player.setHealth(40);
        player.setHealth(30);
        player.setHealth(20);
        player.setHealth(10);
        player.setHealth(0);
    }
}
