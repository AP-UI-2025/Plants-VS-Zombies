package org.example.plantsandzombies.Controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import java.io.IOException;

public class MainMenuController {
    @FXML
    private Label messageLabel;

    public void handleSignUp(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/org/example/plantsandzombies/signup.fxml"));
            Stage stage = new Stage();
            stage.setTitle("Sign Up");
            Scene scene = new Scene(root);
            stage.setScene(scene);
            org.example.plantsandzombies.Util.StageUtil.makeFullScreen(stage, scene);
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
            messageLabel.setText("Failed to load sign-up page.");
        }
    }

    public void handleLogin(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/org/example/plantsandzombies/login.fxml"));
            Stage stage = new Stage();
            stage.setTitle("Login");
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
            messageLabel.setText("Failed to load login page.");
        }
    }

    public void handleExit(ActionEvent event) {
        Stage stage = (Stage) messageLabel.getScene().getWindow();
        stage.close();
    }
}

