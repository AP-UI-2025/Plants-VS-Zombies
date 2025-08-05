package org.example.plantsandzombies.Model.Zombie;

import javafx.scene.image.Image;

public class SimpleZombie extends Zombie {

    public SimpleZombie(Image image) {
        super(image, 100, 0.1);
        setNormalImage(image);
        Image eatingImage = new Image(getClass().getResourceAsStream(
                "/org/example/plantsandzombies/zombies/ZombieAttack.gif"));
        setEatingImage(eatingImage);
        setFitWidth(280);
        setFitHeight(190);
    }

    @Override
    public void takeDamage(int damage) {
        super.takeDamage(damage);

        if (getHealth() <= 70) {

            this.setImage(new Image(getClass().getResourceAsStream(
                    "/org/example/plantsandzombies/zombies/ZombieLostHead.gif")));

        };
    }
}
