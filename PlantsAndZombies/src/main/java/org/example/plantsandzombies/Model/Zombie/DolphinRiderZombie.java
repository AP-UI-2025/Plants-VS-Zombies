package org.example.plantsandzombies.Model.Zombie;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.image.Image;
import javafx.util.Duration;

public class DolphinRiderZombie extends Zombie {
    private boolean hasDolphin = true;

    public DolphinRiderZombie(Image image) {
        super(image, 150, 0.6);
        setNormalImage(image);
        Image eatingImage = new Image(getClass().getResourceAsStream(
                "/org/example/plantsandzombies/zombies/Attack.gif"));
        setEatingImage(eatingImage);
        setFitWidth(400);
        setFitHeight(350);
        setupJumpAnimation();
    }

    private void setupJumpAnimation() {
        Timeline jumpTimeline = new Timeline(
                new KeyFrame(Duration.seconds(0.5), e -> {
                    this.setLayoutY(this.getLayoutY() - 15); // پرش به بالا
                    this.setRotate(-10); // چرخش هنگام پرش
                }),
                new KeyFrame(Duration.seconds(1), e -> {
                    this.setLayoutY(this.getLayoutY() + 15); // بازگشت به پایین
                    this.setRotate(0); // بازگشت به حالت عادی
                })
        );
        jumpTimeline.setCycleCount(Timeline.INDEFINITE);
        jumpTimeline.play();
    }

    public void dolphinJump() {
        // پرش بزرگ دلفین برای عبور از گیاهان
        if (hasDolphin) {
            this.setLayoutY(this.getLayoutY() - 50);
            this.setLayoutX(this.getLayoutX() + 60); // جهش به جلو
            this.hasDolphin = false;
            // تغییر تصویر پس از پرش
            this.setImage(new Image(getClass().getResourceAsStream(
                    "/org/example/plantsandzombies/zombies/Walk2dolphin.gif")));
        }
    }

    @Override
    public void takeDamage(int amount) {
        // وقتی دلفین دارد آسیب کمتری می‌بیند
        if (hasDolphin) {
            super.takeDamage(amount / 2);
        } else {
            super.takeDamage(amount);
        }
    }
}