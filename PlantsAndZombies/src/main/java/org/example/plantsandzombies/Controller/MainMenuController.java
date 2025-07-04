package org.example.plantsandzombies.Controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextInputDialog;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import org.example.plantsandzombies.Model.User;

import java.util.*;

public class MainMenuController {
    private static int userIdCounter = 1000;
    private static Map<String, User> users = new HashMap<>();

    @FXML
    private Label messageLabel;

    @FXML
    private ImageView logoImage;

    public void initialize() {
        logoImage.setImage(new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/blah/logo.jpg")));
    }

    public void handleSignUp(ActionEvent event) {
        TextInputDialog usernameDialog = new TextInputDialog();
        usernameDialog.setHeaderText("Enter username:");
        Optional<String> usernameOpt = usernameDialog.showAndWait();

        if (usernameOpt.isEmpty()) return;
        String username = usernameOpt.get();

        if (users.containsKey(username)) {
            messageLabel.setText("Username already exists!");
            return;
        }

        TextInputDialog passwordDialog = new TextInputDialog();
        passwordDialog.setHeaderText("Enter password:");
        Optional<String> passwordOpt = passwordDialog.showAndWait();

        if (passwordOpt.isEmpty()) return;
        String password = passwordOpt.get();

        users.put(username, new User(username, password, userIdCounter++));
        messageLabel.setText("Sign up successful!");
    }

    public void handleLogin(ActionEvent event) {
        TextInputDialog usernameDialog = new TextInputDialog();
        usernameDialog.setHeaderText("Enter username:");
        Optional<String> usernameOpt = usernameDialog.showAndWait();

        if (usernameOpt.isEmpty()) return;
        String username = usernameOpt.get();

        if (!users.containsKey(username)) {
            messageLabel.setText("User not found. Please sign up first.");
            return;
        }

        TextInputDialog passwordDialog = new TextInputDialog();
        passwordDialog.setHeaderText("Enter password:");
        Optional<String> passwordOpt = passwordDialog.showAndWait();

        if (passwordOpt.isEmpty()) return;
        String password = passwordOpt.get();

        User user = users.get(username);
        if (user.getPassword().equals(password)) {
            messageLabel.setText("Login successful! User ID: " + user.getId());
        } else {
            messageLabel.setText("Incorrect password.");
        }
    }

    public void handleExit(ActionEvent event) {
        Stage stage = (Stage) messageLabel.getScene().getWindow();
        stage.close();
    }

}


