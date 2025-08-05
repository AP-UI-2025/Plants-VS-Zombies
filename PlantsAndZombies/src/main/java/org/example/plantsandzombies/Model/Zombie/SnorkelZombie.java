package org.example.plantsandzombies.Model.Zombie;

import javafx.scene.image.Image;

public class SnorkelZombie extends Zombie {
    private boolean isUnderwater = true;

    public SnorkelZombie(Image image) {
        super(image, 200, 0.4);
        setNormalImage(image);
        Image eatingImage = new Image(getClass().getResourceAsStream(
                "/org/example/plantsandzombies/zombies/snorkel.gif"));
        setEatingImage(eatingImage);
        setFitWidth(260);
        setFitHeight(300);
    }

    @Override
    public void takeDamage(int amount) {
        if (isUnderwater) {
            super.takeDamage(amount / 2);
        } else {
            super.takeDamage(amount);
        }
    }

    public void surface() {
        this.isUnderwater = false;
        this.setImage(new Image(getClass().getResourceAsStream(
                "/org/example/plantsandzombies/zombies/Sink.gif")));
    }

    public boolean isUnderwater() {
        return isUnderwater;
    }
}