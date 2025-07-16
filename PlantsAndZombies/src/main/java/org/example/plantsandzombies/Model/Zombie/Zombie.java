package org.example.plantsandzombies.Model.Zombie;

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
        setFitWidth(180);
        setFitHeight(155);
    }

    public int getHealth() {
        return health;
    }

    public void takeDamage(int amount) {
        this.health -= amount;
        System.out.println("Zombie took damage. Current health: " + this.health);    }

    public boolean isDead() {
        System.out.println("Checking if zombie is dead: " + (this.health <= 0));
        return this.health <= 0;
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
