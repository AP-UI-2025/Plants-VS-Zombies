package org.example.plantsandzombies.View;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Rectangle2D;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Screen;
import javafx.stage.Stage;
import javafx.scene.input.KeyCombination;

public class Main extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/org/example/plantsandzombies/menu.fxml"));

        Rectangle2D vb = Screen.getPrimary().getVisualBounds();
        Scene scene = new Scene(root, vb.getWidth(), vb.getHeight());

        primaryStage.setTitle("Plants Vs Zombies");
        primaryStage.setScene(scene);

        // تمام‌صفحه امن (بدون خروج تصادفی)
        primaryStage.setFullScreenExitKeyCombination(KeyCombination.NO_MATCH);
        primaryStage.setFullScreen(true);          // تمام‌صفحه
        primaryStage.setResizable(true);           // اجازهٔ تغییر اندازه
        primaryStage.show();
    }

    public static void main(String[] args) { launch(args); }
}
