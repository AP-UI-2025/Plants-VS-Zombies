package org.example.plantsandzombies.Model;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.animation.TranslateTransition;
import javafx.util.Duration;

public class LawnMower extends ImageView {
    private boolean used = false;
    private boolean isActive = false;

    public LawnMower() {
        super(new Image(LawnMower.class.getResourceAsStream("/org/example/plantsandzombies/images/Tractor.png")));
        setFitWidth(120);
        setFitHeight(90);
    }

    public boolean isUsed() {
        return used;
    }

    public boolean isActive() {
        return isActive;
    }

    public void activate() {
        if (!used) {
            used = true;
            isActive = true;
        }
    }

    public void deactivate() {
        isActive = false;
    }
}