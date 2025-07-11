package org.example.plantsandzombies.Controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.stage.Stage;
import org.example.plantsandzombies.Model.User;

import java.io.IOException;

public class HomeController {
    @FXML
    private Label welcomeLabel;
    @FXML
    private VBox levelsBox;
    private User currentUser;

    public void initialize() {
        if (mediaPlayer == null) {
            Media sound = new Media(getClass().getResource("/org/example/plantsandzombies/music/musiccc.mp3").toExternalForm());
            mediaPlayer = new MediaPlayer(sound);
            mediaPlayer.setCycleCount(MediaPlayer.INDEFINITE);
            mediaPlayer.play();
        }
    }

    public void setUser(User user) {
        this.currentUser = user;
        welcomeLabel.setText("Hi " + user.getUsername() + " 🌟Score:  " + user.getScore());
    }

    @FXML
    private MediaPlayer mediaPlayer;


    @FXML
    public void handleDayMode() {
        showLevels("Day");
    }

    @FXML
    public void handleNightMode() {
        int unlockedDayLevel = currentUser.getHighestLevel("Day");
        if (unlockedDayLevel < 6) {
            javafx.scene.control.Alert alert = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.INFORMATION);
            alert.setTitle("Night Mode Locked 🌙");
            alert.setHeaderText(null);
            alert.setContentText("Finish Day - Stage 6 to unlock Night mode!\nKeep fighting the zombies ☀️🧟‍♂️");

            alert.showAndWait();
            return;
        }
        showLevels("Night");
    }

    private void showLevels(String mode) {
        levelsBox.getChildren().clear();
        levelsBox.setVisible(true);
        int unlockedLevel = currentUser.getHighestLevel(mode);
        for (int i = 1; i <= 6; i++) {
            {
                Button levelBtn = new Button(mode + " -Stage " + i);
                levelBtn.setDisable(i > unlockedLevel);
                int finalI = i;
                levelBtn.setOnAction(e -> startLevel(mode, finalI));
                levelsBox.getChildren().add(levelBtn);
            }
        }
    }

    private void startLevel(String mode, int level) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/plantsandzombies/game.fxml"));
            Parent root = loader.load();

            GameController controller = loader.getController();
            controller.setUser(currentUser);

            controller.setMode(mode);
            controller.setLevel(level);

            Stage stage = (Stage) welcomeLabel.getScene().getWindow(); // همون صفحه رو عوض کن، نه صفحه جدید
            stage.setScene(new Scene(root));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    @FXML
    public void handleScoreTable() {

    }

    @FXML
    public void handleSettings() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/plantsandzombies/setting.fxml"));
            Parent root = loader.load();

            SettingController controller = loader.getController();
            controller.setUser(currentUser);
            controller.setMediaPlayer(mediaPlayer);

            Stage stage = new Stage();
            stage.setTitle("Settings");
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void main() {

    }
}
