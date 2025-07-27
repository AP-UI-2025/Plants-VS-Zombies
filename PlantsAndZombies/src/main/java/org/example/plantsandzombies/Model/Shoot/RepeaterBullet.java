package org.example.plantsandzombies.Model.Shoot;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.util.Duration;
import javafx.animation.TranslateTransition;

public class RepeaterBullet extends ImageView {
    private boolean alreadyHit = false;

    public RepeaterBullet() {
        super(new Image(RepeaterBullet.class.getResourceAsStream("/org/example/plantsandzombies/images/pea.gif")));
        setFitWidth(80);
        setFitHeight(55);
    }

    public void shoot(double fromX, double fromY, Runnable onHit) {
        // استفاده از یک ترد برای شلیک دو گلوله پشت سر هم و سپس مکث
        new Thread(() -> {
            // شلیک اول
            shootSingleBullet(fromX, fromY);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            // شلیک دوم
            shootSingleBullet(fromX, fromY);
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            shoot(fromX, fromY, onHit);
        }).start();
    }

    private void shootSingleBullet(double fromX, double fromY) {
        RepeaterBullet bullet = new RepeaterBullet();
        bullet.setLayoutX(fromX);
        bullet.setLayoutY(fromY);
        javafx.scene.layout.Pane gamePane = (javafx.scene.layout.Pane) getParent();
        gamePane.getChildren().add(bullet);

        TranslateTransition transition = new TranslateTransition(Duration.seconds(2), bullet);
        transition.setByX(1000);
        transition.setOnFinished(e -> {
            if (bullet.getParent() != null)
                gamePane.getChildren().remove(bullet);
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
