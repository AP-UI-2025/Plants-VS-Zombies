package org.example.plantsandzombies.Model;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class LawnMower extends ImageView {
    private boolean used = false;

    public LawnMower() {
        super(new Image(LawnMower.class.getResourceAsStream("/org/example/plantsandzombies/images/Tractor.png")));
        setFitWidth(120);
        setFitHeight(90);
    }

    public boolean isUsed() {
        return used;
    }

    public void activate() {
        used = true;
    }

    public void setUsed(boolean used) {
        this.used = used;
    }

}
