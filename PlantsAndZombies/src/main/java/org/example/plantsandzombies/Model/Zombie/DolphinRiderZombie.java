package org.example.plantsandzombies.Model.Zombie;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.image.Image;
import javafx.util.Duration;

public class DolphinRiderZombie extends Zombie {
    private boolean hasDolphin = true;

    public DolphinRiderZombie(Image image) {
        super(image, 150, 0.4);
        setNormalImage(image);
        Image eatingImage = new Image(getClass().getResourceAsStream(
                "/org/example/plantsandzombies/zombies/Walk2dolphin.gif"));
        setEatingImage(eatingImage);
        setFitWidth(420);
        setFitHeight(380);
    }

    @Override
    public void takeDamage(int damage) {
        super.takeDamage(damage);

        if (getHealth() <= 50) {

            this.setImage(new Image(getClass().getResourceAsStream(
                    "/org/example/plantsandzombies/zombies/Attack.gif")));

        };
    }
}