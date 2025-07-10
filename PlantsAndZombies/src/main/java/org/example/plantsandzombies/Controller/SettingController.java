package org.example.plantsandzombies.Controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.media.MediaPlayer;
import javafx.stage.Stage;
import org.example.plantsandzombies.Model.Database;
import org.example.plantsandzombies.Model.User;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class SettingController {
    @FXML private TextField usernameField;
    @FXML private TextField emailField;
    @FXML private TextField ageField;
    @FXML private Slider volumeSlider;
    @FXML private Label messageLabel;
    @FXML private PasswordField passwordField;


    private User currentUser;
    private MediaPlayer mediaPlayer;

    public void setUser(User user) {
        this.currentUser = user;
        usernameField.setText(user.getUsername());
        emailField.setText(user.getEmail());
        ageField.setText(String.valueOf(user.getAge()));
        passwordField.setText(user.getPassword());
    }

    public void setMediaPlayer(MediaPlayer player) {
        this.mediaPlayer = player;
        if (mediaPlayer != null) {
            volumeSlider.setValue(mediaPlayer.getVolume());
        }

    }

    @FXML
    public void handleVolumeChange() {
        if (mediaPlayer != null) {
            mediaPlayer.setVolume(volumeSlider.getValue());
        }
    }

    @FXML
    public void handleToggleMute() {
        if (mediaPlayer != null) {
            mediaPlayer.setMute(!mediaPlayer.isMute());
        }

    }

    @FXML
    public void handleSave() {
        String newUsername = usernameField.getText().trim();
        String newEmail = emailField.getText().trim();
        String newPassword = passwordField.getText().trim();
        int newAge;

        try {
            newAge = Integer.parseInt(ageField.getText().trim());
        } catch (NumberFormatException e) {
            messageLabel.setText("Age must be a number.");
            return;
        }

        try (Connection conn = Database.connect()) {
            String sql = "UPDATE users SET username = ?, password = ?, email = ?, age = ? WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, newUsername);
            stmt.setString(2, newPassword);
            stmt.setString(3, newEmail);
            stmt.setInt(4, newAge);
            stmt.setInt(5, currentUser.getId());
            stmt.executeUpdate();

            currentUser.setUsername(newUsername);
            currentUser.setPassword(newPassword);
            currentUser.setEmail(newEmail);
            currentUser.setAge(newAge);

            messageLabel.setText("Changes saved successfully.");
        } catch (SQLException e) {
            e.printStackTrace();
            messageLabel.setText("Database error.");
        }
    }
//
}
