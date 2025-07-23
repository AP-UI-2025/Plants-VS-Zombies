package org.example.plantsandzombies.Model.Shoot;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.util.Duration;
import javafx.animation.TranslateTransition;

public class RepeaterBullet extends ImageView {
    private boolean alreadyHit = false;

    public RepeaterBullet() {
        super(new Image(RepeaterBullet.class.getResourceAsStream("/org/example/plantsandzombies/images/pea.png")));
        setFitWidth(35);
        setFitHeight(35);
    }

    public void shoot(double fromX, double fromY, Runnable onHit) {
        // استفاده از یک ترد برای شلیک دو گلوله پشت سر هم و سپس مکث
        new Thread(() -> {
            // شلیک اول
            shootSingleBullet(fromX, fromY);

            // شلیک دوم بعد از 0.1 ثانیه
            try {
                Thread.sleep(500);  // فاصله 0.1 ثانیه بین دو شلیک
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            // شلیک دوم
            shootSingleBullet(fromX, fromY);

            // پس از مکث 2 ثانیه دوباره شلیک‌ها را تکرار کن
            try {
                Thread.sleep(2000);  // مکث 2 ثانیه
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            // دوباره شلیک دو گلوله پشت سر هم
            shoot(fromX, fromY, onHit);  // فراخوانی دوباره متد برای تکرار شلیک
        }).start();  // اجرای ترد
    }

    private void shootSingleBullet(double fromX, double fromY) {
        RepeaterBullet bullet = new RepeaterBullet();
        bullet.setLayoutX(fromX);
        bullet.setLayoutY(fromY);
        javafx.scene.layout.Pane gamePane = (javafx.scene.layout.Pane) getParent();
        gamePane.getChildren().add(bullet);

        // حرکت گلوله با TranslateTransition
        TranslateTransition transition = new TranslateTransition(Duration.seconds(2), bullet);
        transition.setByX(1000); // حرکت به سمت راست
        transition.setOnFinished(e -> {
            if (bullet.getParent() != null)
                gamePane.getChildren().remove(bullet); // حذف گلوله بعد از پایان حرکت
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
