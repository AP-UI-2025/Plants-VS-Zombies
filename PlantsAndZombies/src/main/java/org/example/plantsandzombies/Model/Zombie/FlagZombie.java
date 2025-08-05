package org.example.plantsandzombies.Model.Zombie;


import javafx.animation.PauseTransition;
import javafx.animation.ScaleTransition;
import javafx.scene.image.Image;
import javafx.util.Duration;


public class FlagZombie extends Zombie {
    public FlagZombie(Image image) {
        super(image, 200, 0.3);
        setNormalImage(image);
        Image eatingImage = new Image(getClass().getResourceAsStream(
                "/org/example/plantsandzombies/zombies/FlagZombieAttack.gif"));
        setEatingImage(eatingImage);
        setFitWidth(300);
        setFitHeight(200);
    }

    @Override
    public void takeDamage(int damage) {
        super.takeDamage(damage);

        if (getHealth() <= 50) {

            this.setImage(new Image(getClass().getResourceAsStream(
                    "/org/example/plantsandzombies/zombies/FlagZombieLostHead.gif")));

        };
    }
}
