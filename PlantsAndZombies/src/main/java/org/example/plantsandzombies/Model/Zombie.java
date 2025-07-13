package org.example.plantsandzombies.Model;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class Zombie extends ImageView {
    private int health;
    private double speed;
    private boolean isAttacking;

    public Zombie(Image image, int health, double speed) {
        super(image);
        this.health = health;
        this.speed = speed;
        this.isAttacking = false;
        setFitWidth(280);
        setFitHeight(180);
    }

    public int getHealth() {
        return health;
    }

    public void takeDamage(int amount) {
        health -= amount;
    }

    public boolean isDead() {
        return health <= 0;
    }

    public double getSpeed() {
        return speed;
    }

    public void setAttacking(boolean attacking) {
        this.isAttacking = attacking;
    }

    public boolean isAttacking() {
        return isAttacking;
    }
}
