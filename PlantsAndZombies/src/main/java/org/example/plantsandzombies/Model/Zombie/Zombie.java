package org.example.plantsandzombies.Model.Zombie;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class Zombie extends ImageView {
    private int health;
    private double speed;
    private boolean isAttacking;
    private double originalSpeed;
    private boolean hypnotized = false;


    public Zombie(Image image, int health, double speed) {
        super(image);
        this.health = health;
        this.speed = speed;
        this.originalSpeed = speed;
        this.isAttacking = false;
        setFitWidth(200);
        setFitHeight(175);
    }

    public int getHealth() {
        return health;
    }

    public void takeDamage(int amount) {
        this.health -= amount;
    }

    public boolean isDead() {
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
    public void setHealth(int health) {
        this.health = health;
    }
    public void setSpeed(double speed) {
        this.speed = speed;
    }

    public double getOriginalSpeed() {
        return originalSpeed;
    }


    public boolean isHypnotized() {
        return hypnotized;
    }

    public void setHypnotized(boolean hypnotized) {
        this.hypnotized = hypnotized;
    }
}
