package org.example.plantsandzombies.Model.Zombie;

import javafx.scene.image.Image;

public class ConeheadZombie extends Zombie {
    public ConeheadZombie(Image image) {
        super(image, 250, 0.1);
        setFitWidth(150);
        setFitHeight(180);
    }
}
