package org.example.plantsandzombies.Model;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.util.Duration;
import javafx.animation.TranslateTransition;

public class Bullet extends ImageView {
    public Bullet() {
        super(new Image(Bullet.class.getResourceAsStream("/org/example/plantsandzombies/blah/pea.png")));
        setFitWidth(35);
        setFitHeight(35);
    }

    public void shoot(double fromX, double fromY, Runnable onHit) {
        setLayoutX(fromX);
        setLayoutY(fromY);

        TranslateTransition transition = new TranslateTransition(Duration.seconds(3), this);
        transition.setByX(1000);
        transition.setOnFinished(e -> {
            if (getParent() != null)
                ((javafx.scene.layout.Pane) getParent()).getChildren().remove(this);
        });
        transition.play();
    }
}
