package org.example.plantsandzombies.Controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import org.example.plantsandzombies.Model.User;

import java.util.Map;

public class LoginController {
    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label messageLabel;

    private static Map<String, User> users = SignUpController.users;

    public void handleLogin(ActionEvent event) {
        String username = usernameField.getText().trim();
        String password = passwordField.getText();

        if (!users.containsKey(username)) {
            messageLabel.setText("Username not found.");
            return;
        }

        User user = users.get(username);
        if (!user.getPassword().equals(password)) {
            messageLabel.setText("Incorrect password.");
        } else {
            messageLabel.setText("Welcome, " + username + "! Your ID: " + user.getId());
        }
    }

    public void handleBack(ActionEvent event) {
        ((Stage) messageLabel.getScene().getWindow()).close();
    }
}
