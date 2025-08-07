
package org.example.plantsandzombies.Model.Shoot;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class FumeShooter extends ImageView {
    private int penetrationCount = 0;

    public FumeShooter() {
        super(new Image(FumeShooter.class.getResourceAsStream("/org/example/plantsandzombies/images/FumeShroomBullet.gif")));
        setFitWidth(70);
        setFitHeight(70);
    }

    public boolean canHitAgain() {
        // حداکثر تعداد زامبی‌هایی که می‌تواند از آنها عبور کند
        int maxPenetration = 3;
        return penetrationCount < maxPenetration;
    }

    public void incrementPenetration() {
        penetrationCount++;
    }

}

