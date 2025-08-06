package org.example.plantsandzombies.Model.Shoot;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class FumeShooter extends ImageView {
    private boolean alreadyHit = false;

    public FumeShooter() {
        super(new Image(Bullet.class.getResourceAsStream("/org/example/plantsandzombies/images/FumeShroomBullet.gif")));
        setFitWidth(70);
        setFitHeight(70);
    }

    public boolean hasHit() {
        return alreadyHit;
    }

    public void markHit() {
        this.alreadyHit = true;
    }
}

