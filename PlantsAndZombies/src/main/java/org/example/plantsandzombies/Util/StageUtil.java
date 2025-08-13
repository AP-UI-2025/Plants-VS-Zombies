package org.example.plantsandzombies.Util;

import javafx.geometry.Rectangle2D;
import javafx.scene.Scene;
import javafx.stage.Screen;
import javafx.stage.Stage;
import javafx.scene.input.KeyCombination;

public final class StageUtil {
    private StageUtil() {}

    public static void makeFullScreen(Stage stage, Scene scene) {
        Rectangle2D vb = Screen.getPrimary().getVisualBounds();
        if (scene != null) {
            scene.getWindow().setWidth(vb.getWidth());
            scene.getWindow().setHeight(vb.getHeight());
        }
        stage.setFullScreenExitKeyCombination(KeyCombination.NO_MATCH);
        stage.setFullScreen(true);
        stage.setResizable(true);
    }
}
