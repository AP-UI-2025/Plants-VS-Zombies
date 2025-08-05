package org.example.plantsandzombies.Model.Zombie;

import javafx.animation.PauseTransition;
import javafx.animation.ScaleTransition;
import javafx.scene.image.Image;
import javafx.util.Duration;

public class NewsPaperZombie extends Zombie {
    private boolean isAngry = false;
    public NewsPaperZombie(Image image) {
        super(image, 400, 0.07);
        setNormalImage(image);
        Image eatingImage = new Image(getClass().getResourceAsStream(
                "/org/example/plantsandzombies/zombies/HeadAttack1.gif"));
        setEatingImage(eatingImage);
        setFitWidth(320);
        setFitHeight(220);
    }


    @Override
    public void takeDamage(int damage) {
        super.takeDamage(damage);

        if (!isAngry && getHealth() <= 350) {
            isAngry = true;
            setSpeed(0);

            this.setImage(new Image(getClass().getResourceAsStream(
                    "/org/example/plantsandzombies/zombies/LostNewspaper.gif")));

            ScaleTransition scale = new ScaleTransition(Duration.seconds(0.5), this);
            scale.setToX(1.2);
            scale.setToY(1.2);
            scale.setAutoReverse(true);
            scale.setCycleCount(2);

            PauseTransition pause = new PauseTransition(Duration.seconds(1));
            pause.setOnFinished(e -> {
                setSpeed(1.5);

                this.setImage(new Image(getClass().getResourceAsStream(
                        "/org/example/plantsandzombies/zombies/Die4.gif")));

            });

            scale.setOnFinished(e -> pause.play());
            scale.play();
        }
    }
}
