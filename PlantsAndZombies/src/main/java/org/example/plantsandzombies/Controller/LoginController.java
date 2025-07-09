package org.example.plantsandzombies.Controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import org.example.plantsandzombies.Model.Database;
import org.example.plantsandzombies.Model.User;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LoginController {
    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label messageLabel;

    public void handleLogin(ActionEvent event) {
        String username = usernameField.getText().trim();
        String password = passwordField.getText();

        if (username.isEmpty() || password.isEmpty()) {
            messageLabel.setText("Please enter both username and password.");
            return;
        }

        String sql = "SELECT id, password FROM users WHERE username = ?";

        try (Connection conn = Database.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();

            if (!rs.next()) {
                messageLabel.setText("Username not found.");
            } else {
                String storedPassword = rs.getString("password");
                if (storedPassword.equals(password)) {
                    int id = rs.getInt("id");
                    messageLabel.setText("Welcome, " + username + "! Your ID: " + id);
                } else {
                    messageLabel.setText("Incorrect password.");
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
            messageLabel.setText("Database error occurred.");
        }
    }

    public void handleBack(ActionEvent event) {
        ((Stage) messageLabel.getScene().getWindow()).close();
    }
}
