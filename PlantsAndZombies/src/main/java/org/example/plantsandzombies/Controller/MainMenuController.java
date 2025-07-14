package org.example.plantsandzombies.Controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class MainMenuController {
    @FXML
    private Label messageLabel;

    @FXML
    private ImageView logoImage;

    @FXML
    private VBox mainVBox;

    public void initialize(URL url, ResourceBundle resourceBundle) {
        logoImage.setImage(new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/images/logo1.jpg")));
        logoImage.fitWidthProperty().bind(mainVBox.widthProperty());
        logoImage.fitHeightProperty().bind(mainVBox.heightProperty());
        logoImage.setPreserveRatio(false);
    }


    public void handleSignUp(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/org/example/plantsandzombies/signup.fxml"));
            Stage stage = new Stage();
            stage.setTitle("Sign Up");
            stage.setScene(new Scene(root));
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

