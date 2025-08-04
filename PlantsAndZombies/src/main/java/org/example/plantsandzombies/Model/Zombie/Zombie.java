package org.example.plantsandzombies.Model.Zombie;

import javafx.animation.Timeline;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class Zombie extends ImageView {
    private int health;
    private double speed;
    private boolean isAttacking;
    private final double originalSpeed;
    private boolean hypnotized = false;
    private Image normalImage;
    private Image eatingImage;


    public Zombie(Image image, int health, double speed) {
        super(image);
        this.normalImage = image;
        this.health = health;
        this.speed = speed;
        this.originalSpeed = speed;
        this.isAttacking = false;
        setFitWidth(200);
        setFitHeight(175);
    }
    public void setEatingImage(Image eatingImage) {
        this.eatingImage = eatingImage;
    }

    public void startEating() {
        if (normalImage == null || this.getImage() != normalImage) {
            this.normalImage = this.getImage();
        }
        if (eatingImage != null) {
            this.setImage(eatingImage);
        }
        this.setAttacking(true);
        this.setSpeed(0);
    }

    public void stopEating() {
        if (normalImage != null) {
            this.setImage(normalImage);
        }
        this.setAttacking(false);
        this.setSpeed(originalSpeed);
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
    public Image getNormalImage() {
        return normalImage;
    }

    public void setNormalImage(Image image) {
        this.normalImage = image;
    }

}
