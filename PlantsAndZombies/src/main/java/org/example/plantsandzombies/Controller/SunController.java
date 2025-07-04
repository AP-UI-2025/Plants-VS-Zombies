package org.example.plantsandzombies.Controller;

import javafx.application.Platform;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

import java.util.Random;

public class SunController {
    private Pane gamePane;
    private Image sunImage;
    private Random random;

    public SunController(Pane gamePane) {
        this.gamePane = gamePane;
        this.sunImage = new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/blah/sun.gif"));
        this.random = new Random();
        startSunThread();
    }

    private void startSunThread() {
        Thread thread = new Thread(() -> {
            while (true) {
                try {
                    Thread.sleep(15000); // هر ۱۵ ثانیه
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                Platform.runLater(() -> {
                    ImageView sun = new ImageView(sunImage);
                    sun.setFitWidth(50);
                    sun.setFitHeight(50);

                    double x = random.nextDouble() * (gamePane.getWidth() - 50);
                    sun.setLayoutX(x);
                    sun.setLayoutY(0);

                    gamePane.getChildren().add(sun);

                    new Thread(() -> {
                        try {
                            for (int i = 0; i < 300; i++) {
                                double finalI = i;
                                Platform.runLater(() -> sun.setLayoutY(finalI));
                                Thread.sleep(10);
                            }
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }).start();
                });
            }
        });
        thread.setDaemon(true);
        thread.start();
    }
}