package org.example.plantsandzombies.Controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Modality;
import javafx.stage.Stage;
import org.example.plantsandzombies.Model.Database;
import org.example.plantsandzombies.Model.Player;
import java.io.IOException;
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

        String sql = "SELECT id, password, age, email, score FROM users WHERE username = ?";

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
                    String email = rs.getString("email");
                    int age = rs.getInt("age");
                    int score = rs.getInt("score");

                    try {

                        Player user = new Player(username, storedPassword, id, age, email, score);
                        user.loadUserDataFromDB();

                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/plantsandzombies/Home.fxml"));
                        Parent root = loader.load();
                        HomeController controller = loader.getController();
                        controller.setUser(user);


                        Stage stage = new Stage();
                        stage.initModality(Modality.APPLICATION_MODAL);
                        stage.setTitle("Home");
                        Scene scene = new Scene(root);
                        stage.setScene(scene);
                        org.example.plantsandzombies.Util.StageUtil.makeFullScreen(stage, scene);
                        stage.show();


                        ((Stage) messageLabel.getScene().getWindow()).close();
                    } catch (IOException e) {
                        e.printStackTrace();
                        messageLabel.setText("Failed to load Home page.");
                    }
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


