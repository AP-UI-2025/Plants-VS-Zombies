package org.example.plantsandzombies.Model;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.util.Duration;
import javafx.animation.TranslateTransition;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;

public class RepeaterBullet extends ImageView {
    private boolean alreadyHit = false;

    public RepeaterBullet() {
        super(new Image(RepeaterBullet.class.getResourceAsStream("/org/example/plantsandzombies/images/pea.png")));
        setFitWidth(35);
        setFitHeight(35);
    }

    public void shoot(double fromX, double fromY, Runnable onHit) {
        setLayoutX(fromX);
        setLayoutY(fromY);

        // شلیک نخود اول
        shootSingleBullet(fromX, fromY);
        shootSingleBullet(fromX, fromY);

        // بعد از 0.5 ثانیه شلیک نخود دوم
        Timeline shootSecondPea = new Timeline(
                new KeyFrame(Duration.seconds(0.1), e -> shootSingleBullet(fromX, fromY)) // فاصله زمانی 0.5 ثانیه
        );
        shootSecondPea.setCycleCount(1);
        shootSecondPea.play();
    }

    private void shootSingleBullet(double fromX, double fromY) {
        // ایجاد نخود جدید
        RepeaterBullet bullet = new RepeaterBullet();
        bullet.setLayoutX(fromX);
        bullet.setLayoutY(fromY);

        // اضافه کردن نخود به صفحه بازی
        javafx.scene.layout.Pane gamePane = (javafx.scene.layout.Pane) getParent();
        gamePane.getChildren().add(bullet);

        // حرکت نخود با TranslateTransition
        TranslateTransition transition = new TranslateTransition(Duration.seconds(3), bullet);
        transition.setByX(1000); // حرکت به سمت راست
        transition.setOnFinished(e -> {
            if (bullet.getParent() != null)
                gamePane.getChildren().remove(bullet); // حذف نخود بعد از پایان حرکت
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
