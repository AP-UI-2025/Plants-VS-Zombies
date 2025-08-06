package org.example.plantsandzombies.Model.Shoot;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class StarFruit extends ImageView {
    private boolean alreadyHit = false;

    public StarFruit() {
        super(new Image(Bullet.class.getResourceAsStream("/org/example/plantsandzombies/images/Star.gif")));
        setFitWidth(35);
        setFitHeight(35);
    }

    public boolean hasHit() {
        return alreadyHit;
    }

    public void markHit() {
        this.alreadyHit = true;
    }
}

