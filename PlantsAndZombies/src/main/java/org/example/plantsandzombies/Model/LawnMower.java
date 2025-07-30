package org.example.plantsandzombies.Model;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.animation.TranslateTransition;
import javafx.util.Duration;
import org.example.plantsandzombies.Controller.GameController;

public class LawnMower extends ImageView {
    private boolean used = false;
    private boolean isActive = false;
    private GameController gameController;

    public LawnMower(GameController gameController) {
        super(new Image(LawnMower.class.getResourceAsStream("/org/example/plantsandzombies/images/Tractor.png")));
        this.gameController = gameController;
        setFitWidth(120);
        setFitHeight(90);
    }

    public boolean isUsed() {
        return used;
    }

    public boolean isActive() {
        return isActive;
    }

    public void activate() {
        if (!used) {
            used = true;
            isActive = true;
            moveAndKillZombies();
        }
    }

    private void moveAndKillZombies() {
        // حرکت تراکتور به سمت راست
        TranslateTransition move = new TranslateTransition(Duration.seconds(4), this);
        move.setByX(1400); // حرکت تا انتهای صفحه

        // کشتن زامبی‌های همردیف
        move.setOnFinished(event -> {
            isActive = false;
            gameController.killZombiesInRow((int) ((getLayoutY() - 170) / 120));
            gameController.removeLawnMower(this); // حذف پس از اتمام

        });
        move.play();
    }
}