package org.example.plantsandzombies.Model.Shoot;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class RepeaterBullet extends ImageView {
    private boolean alreadyHit = false;

    public RepeaterBullet() {
        super(new Image(RepeaterBullet.class.getResourceAsStream("/org/example/plantsandzombies/images/pea.gif")));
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
