package org.example.plantsandzombies.Model.Zombie;

import javafx.scene.image.Image;

public class SimpleZombie extends Zombie {

    public SimpleZombie(Image image) {
        super(image, 100, 0.1);
        setFitWidth(270);
        setFitHeight(180);
    }
}
