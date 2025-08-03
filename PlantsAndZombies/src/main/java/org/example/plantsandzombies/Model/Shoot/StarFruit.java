package org.example.plantsandzombies.Model.Shoot;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.util.Duration;
import javafx.animation.TranslateTransition;

public class StarFruit extends ImageView {
    private boolean alreadyHit = false;

    public StarFruit() {
        super(new Image(Bullet.class.getResourceAsStream("/org/example/plantsandzombies/images/Star.gif")));
        setFitWidth(35);
        setFitHeight(35);
    }

    public void shoot(double fromX, double fromY, Runnable onHit) {
        setLayoutX(fromX);
        setLayoutY(fromY);

        TranslateTransition transition = new TranslateTransition(Duration.seconds(4), this);
        transition.setByX(1500);
        transition.setOnFinished(e -> {
            if (getParent() != null)
                ((javafx.scene.layout.Pane) getParent()).getChildren().remove(this);
        });
        transition.play();
    }


    public boolean hasHit() {
        return alreadyHit;
    }

    public void markHit() {
        this.alreadyHit = true;
    }
}

