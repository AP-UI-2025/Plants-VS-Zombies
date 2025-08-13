package org.example.plantsandzombies.Controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.stage.Stage;
import org.example.plantsandzombies.Model.Player;

import java.io.IOException;
public class HomeController {
    @FXML
    private Label welcomeLabel;
    @FXML
    private HBox levelsBox;
    @FXML
    private Player currentUser;
    @FXML
    public static MediaPlayer mediaPlayer;

    public void initialize() {
        if (mediaPlayer == null) {
            try {
                Media sound = new Media(getClass().getResource("/org/example/plantsandzombies/music/musiccc.mp3").toExternalForm());
                mediaPlayer = new MediaPlayer(sound);
                mediaPlayer.setCycleCount(MediaPlayer.INDEFINITE);
                mediaPlayer.play();
            } catch (Exception e) {
                System.err.println("Error loading music: " + e.getMessage());
            }
        }

        try {
            javafx.scene.text.Font.loadFont(
                    getClass().getResourceAsStream("/fonts/CooperBlack.ttf"), 28
            );
        } catch (Exception ignored) {}
        welcomeLabel.setText("Welcome to Plants & Zombies");
    }

    public void setUser(Player player) {
        this.currentUser = player;
        welcomeLabel.setText("Hi " + player.getUsername() + " 🌟Score:  " + player.getScore());
    }


    @FXML
    public void handleDayMode() {
        showLevels("Day");
    }

    @FXML
    public void handleNightMode() {
        int unlockedDayLevel = currentUser.getHighestLevel("Day");
        if (unlockedDayLevel <= 3) {
            javafx.scene.control.Alert alert = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.INFORMATION);
            alert.setTitle("Night Mode Locked 🌙");
            alert.setHeaderText(null);
            alert.setContentText("Finish Day -Level 3 to unlock Night mode!\nKeep fighting the zombies.️");
            alert.showAndWait();
            return;
        }
        showLevels("Night");
    }

    @FXML
    public void handlePoolMode() {
        int unlockedNightLevel = currentUser.getHighestLevel("Night");
        if (unlockedNightLevel <= 3) {
            javafx.scene.control.Alert alert = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.INFORMATION);
            alert.setTitle("Pool Mode Locked 💧");
            alert.setHeaderText(null);
            alert.setContentText("Finish Night -Level 3 to unlock Fog mode!");
            alert.showAndWait();
            return;
        }
        showLevels("Pool");
    }

    @FXML
    public void handleFogMode() {
        int unlockedPoolLevel = currentUser.getHighestLevel("Pool");
        if (unlockedPoolLevel <= 3) {
            javafx.scene.control.Alert alert = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.INFORMATION);
            alert.setTitle("Fog Mode Locked ☁️");
            alert.setHeaderText(null);
            alert.setContentText("Finish Pool -Level 3 to unlock Pool mode!");
            alert.showAndWait();
            return;
        }
        showLevels("Fog");
    }

    private void showLevels(String mode) {
        levelsBox.getChildren().clear();
        levelsBox.setVisible(true);

        int unlockedLevel = currentUser.getHighestLevel(mode);

        for (int i = 1; i <= 3; i++) {
            VBox stageBox = new VBox(10);
            stageBox.setStyle("-fx-alignment: center;");
            String imagePath;

            switch (mode) {
                case "Day":
                    imagePath = "/org/example/plantsandzombies/images/level" + i + "day.jpg";
                    break;
                case "Night":
                    imagePath = "/org/example/plantsandzombies/images/level" + i + "night.jpg";
                    break;
                case "Pool":
                    imagePath = "/org/example/plantsandzombies/images/level" + i + "pool.jpg";
                    break;
                case "Fog":
                    imagePath = "/org/example/plantsandzombies/images/level" + i + "fog.jpg";
                    break;
                default:
                    imagePath = "/org/example/plantsandzombies/images/level1day.jpg";
            }

            ImageView levelImage = new ImageView(new Image(getClass().getResourceAsStream(imagePath)));
            levelImage.setFitWidth(200);
            levelImage.setFitHeight(250);

            Label levelLabel = new Label("Level " + i);
            levelLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #ffffff;");

            Button playButton = new Button("Play");
            playButton.setStyle("-fx-background-color: #3cb043; -fx-text-fill: white; -fx-font-size: 16px; -fx-font-weight: bold; -fx-cursor: hand;");
            playButton.setDisable(i > unlockedLevel);
            if((mode.equals("Pool")|| mode.equals("Fog")) && unlockedLevel==0) {
                playButton.setDisable(false);
            }

            int finalI = i;
            playButton.setOnAction(e -> startLevel(mode, finalI));

            stageBox.getChildren().addAll(levelImage, levelLabel, playButton);

            levelsBox.getChildren().add(stageBox);
        }
    }

    private void startLevel(String mode, int level) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/plantsandzombies/game.fxml"));
            Parent root = loader.load();

            GameController controller = loader.getController();
            controller.setMode(mode);
            controller.setLevel(level);
            controller.setUser(currentUser);
            controller.manualInitialize();

            Stage stage = (Stage) welcomeLabel.getScene().getWindow();
            Scene scene = new Scene(root);
            stage.setScene(scene);
            org.example.plantsandzombies.Util.StageUtil.makeFullScreen(stage, scene);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    @FXML
    public void handleScoreTable() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/plantsandzombies/scoreboard.fxml"));
            Parent root = loader.load();

            Stage stage = new Stage();
            stage.setTitle("Scoreboard");
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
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
