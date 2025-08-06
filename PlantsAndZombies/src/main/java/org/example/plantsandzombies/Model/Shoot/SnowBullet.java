package org.example.plantsandzombies.Model.Shoot;


import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class SnowBullet extends ImageView {
    private boolean alreadyHit = false;

    public SnowBullet() {
        super(new Image(Bullet.class.getResourceAsStream("/org/example/plantsandzombies/images/snowpea.gif")));
        setFitWidth(80);
        setFitHeight(55);
    }

    public boolean hasHit() {
        return alreadyHit;
    }

    public void markHit() {
        this.alreadyHit = true;
    }
}

