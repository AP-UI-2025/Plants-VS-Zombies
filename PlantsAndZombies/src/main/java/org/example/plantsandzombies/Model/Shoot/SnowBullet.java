package org.example.plantsandzombies.Model.Shoot;


import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.util.Duration;
import javafx.animation.TranslateTransition;

public class SnowBullet extends ImageView {
    private boolean alreadyHit = false;

    public SnowBullet() {
        super(new Image(Bullet.class.getResourceAsStream("/org/example/plantsandzombies/images/snowpea.png")));
        setFitWidth(40);
        setFitHeight(40);
    }

    public void shoot(double fromX, double fromY, Runnable onHit) {
        setLayoutX(fromX);
        setLayoutY(fromY);

        TranslateTransition transition = new TranslateTransition(Duration.seconds(4), this);
        transition.setByX(1000);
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

