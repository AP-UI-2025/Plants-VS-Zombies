package org.example.plantsandzombies.Model.Zombie;

import javafx.scene.image.Image;

public class ConeheadZombie extends Zombie {
    public ConeheadZombie(Image image) {
        super(image, 250, 0.3);
        setFitWidth(290);
        setFitHeight(200);
    }
}
