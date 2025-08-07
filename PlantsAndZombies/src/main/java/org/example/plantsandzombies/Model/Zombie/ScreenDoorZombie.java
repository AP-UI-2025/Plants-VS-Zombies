package org.example.plantsandzombies.Model.Zombie;

import javafx.scene.image.Image;

public class ScreenDoorZombie extends Zombie {
    public ScreenDoorZombie(Image image) {
        super(image, 600, 0.1);
        setNormalImage(image);
        Image eatingImage = new Image(getClass().getResourceAsStream(
                "/org/example/plantsandzombies/zombies/ScreenDoorZombieAttack.gif"));
        setEatingImage(eatingImage);
        setFitWidth(280);
        setFitHeight(190);
    }

    @Override
    public void takeDamage(int damage) {
        // آسیب پذیری بیشتر در برابر FumeShroom
        if (damage == 30) {
            damage *= 1.5;
        }

        super.takeDamage(damage);

        if (getHealth() <= 90) {
            this.setImage(new Image(getClass().getResourceAsStream(
                    "/org/example/plantsandzombies/zombies/LostHeadWalk1.gif")));
        }
    }
}