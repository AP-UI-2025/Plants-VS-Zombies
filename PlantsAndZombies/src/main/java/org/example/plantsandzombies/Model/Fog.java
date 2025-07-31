package org.example.plantsandzombies.Model;
import javafx.scene.effect.BoxBlur;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

public class Fog {
    private ImageView fogLayer;
    private boolean isActive;
    private BoxBlur fogEffect;

    public Fog(Pane gamePane) {
        this.fogLayer = new ImageView(new Image(getClass().getResourceAsStream(
                "/org/example/plantsandzombies/images/fog0.png")));
        this.fogEffect = new BoxBlur(10, 10, 3);

        fogLayer.setFitWidth(gamePane.getWidth());
        fogLayer.setFitHeight(gamePane.getHeight());
        fogLayer.setOpacity(0.7);
        fogLayer.setEffect(fogEffect);
        gamePane.getChildren().add(fogLayer);
        isActive = true;
    }

    public void activateFog() {
        fogLayer.setVisible(true);
        isActive = true;
    }

    public void deactivateFog() {
        fogLayer.setVisible(false);
        isActive = false;
    }

    public boolean isActive() {
        return isActive;
    }
}
