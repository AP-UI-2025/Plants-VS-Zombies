package org.example.plantsandzombies.Model.Shoot;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class PuffShooter extends ImageView {
    private boolean alreadyHit = false;

    public PuffShooter() {
        super(new Image(Bullet.class.getResourceAsStream("/org/example/plantsandzombies/images/puff.gif")));
        setFitWidth(60);
        setFitHeight(60);
    }

    public boolean hasHit() {
        return alreadyHit;
    }

    public void markHit() {
        this.alreadyHit = true;
    }
}

