package org.example.plantsandzombies.Model.Zombie;

import javafx.scene.image.Image;

public class ConeheadZombie extends Zombie {
    public ConeheadZombie(Image image) {
        super(image, 250, 0.1);
        setNormalImage(image);
        Image eatingImage = new Image(getClass().getResourceAsStream(
                "/org/example/plantsandzombies/zombies/ConeheadZombieAttack.gif"));
        setEatingImage(eatingImage);
        setFitWidth(290);
        setFitHeight(200);
    }
}
