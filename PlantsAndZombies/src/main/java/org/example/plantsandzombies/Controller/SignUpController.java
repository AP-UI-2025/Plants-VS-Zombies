package org.example.plantsandzombies.Controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import org.example.plantsandzombies.Model.User;

import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

public class SignUpController {


    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private TextField ageField;

    @FXML
    private TextField emailField;

    @FXML
    private Label messageLabel;

    public static Map<String, User> users = new HashMap<>();
    private static int idCounter = 1000;

    public void handleSignUp(ActionEvent event) {
        String username = usernameField.getText().trim();
        String password = passwordField.getText();
        String ageText = ageField.getText().trim();
        String email = emailField.getText().trim();

        if (username.isEmpty() || password.isEmpty() || ageText.isEmpty() || email.isEmpty()) {
            messageLabel.setText("Please fill in all fields.");
            return;
        }

        if (users.containsKey(username)) {
            messageLabel.setText("Username already exists.");
            return;
        }

        if (!isValidEmail(email)) {
            messageLabel.setText("Invalid email format.");
            return;
        }

        int age;
        try {
            age = Integer.parseInt(ageText);
        } catch (NumberFormatException e) {
            messageLabel.setText("Age must be a number.");
            return;
        }

        User user = new User(username, password, idCounter++, age, email);
        users.put(username, user);
        messageLabel.setText("Sign up successful! Your ID is " + user.getId());
    }

    private boolean isValidEmail(String email) {
        String emailRegex = "^[\\w-\\.+]+@[\\w-]+\\.[a-z]{2,4}$";
        return Pattern.matches(emailRegex, email);
    }

    public void handleBack(ActionEvent event) {
        ((Stage) messageLabel.getScene().getWindow()).close();
    }
}

