package org.example.plantsandzombies.View;

import javafx.animation.TranslateTransition;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.util.Duration;

import java.util.Random;

public class SunDrop extends ImageView {
    public SunDrop(double startX) {
        super(new Image(SunDrop.class.getResource("/org/example/plantsandzombies/images/sun.gif").toExternalForm()));
        setFitWidth(90);
        setFitHeight(90);
        setX(startX);
        setY(0);

        TranslateTransition transition = new TranslateTransition(Duration.seconds(35), this);
        transition.setByY(400 + new Random().nextInt(150));
        transition.play();
    }
}
