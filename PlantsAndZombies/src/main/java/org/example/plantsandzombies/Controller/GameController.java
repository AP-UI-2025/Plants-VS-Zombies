package org.example.plantsandzombies.Controller;

import javafx.animation.KeyFrame;
import javafx.animation.PauseTransition;
import javafx.animation.Timeline;
import javafx.animation.TranslateTransition;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import javafx.util.Duration;
import org.example.plantsandzombies.Model.User;
import org.example.plantsandzombies.View.SunDrop;

import java.io.IOException;
import java.util.Random;

public class GameController {

    @FXML
    private GridPane gameGrid;

    @FXML
    private Label sunCounter;

    @FXML
    private HBox plantBar;

    @FXML
    private Button btnBack;

    private User currentUser;
    @FXML
    private ImageView backgroundImage;

    @FXML
    private StackPane gameRoot;
    @FXML
    private AnchorPane gamePane;

    private int currentSun = 100;


    public void setUser(User user) {
        this.currentUser = user;
    }

    @FXML
    private void initialize() {
        initGrid();
        sunCounter.setText("🌞 100");
        gameGrid.setStyle("-fx-background-color: transparent;");
        backgroundImage.fitWidthProperty().bind(gameRoot.widthProperty());
        backgroundImage.fitHeightProperty().bind(gameRoot.heightProperty());
        sunCounter.setText("🌞 " + sunValue);
        startSunDrops();
    }


    private void initGrid() {
        int rows = 5;
        int cols = 9;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                String color = (i + j) % 2 == 0 ? "green" : "#006400";
                javafx.scene.layout.Pane cell = new javafx.scene.layout.Pane();
                cell.setStyle("-fx-background-color: " + color + "; -fx-border-color: #567d46;");
                cell.setPrefSize(120, 120);
                gameGrid.add(cell, j, i);
            }
        }
    }

    @FXML
    public void handleBack() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/plantsandzombies/Home.fxml"));
            Parent root = loader.load();

            HomeController homeController = loader.getController();
            homeController.setUser(currentUser);
            Stage stage = (Stage) btnBack.getScene().getWindow();
            stage.setScene(new Scene(root));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private String gameMode;
    private int stageNumber;

    public void setMode(String mode) {
        this.gameMode = mode;
    }

    public void setLevel(int stage) {
        this.stageNumber = stage;
    }

    private int sunValue = 100;

    private void startSunDrops() {
        Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(7), e -> dropSun()));
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
    }

    private void dropSun() {
        ImageView sun = new ImageView(new Image(getClass().getResourceAsStream("/org/example/plantsandzombies/blah/sun.gif")));
        sun.setFitWidth(90);
        sun.setFitHeight(90);

        double startX = 100 + Math.random() * 700;
        double endY = 350 + Math.random() * 300 ;

        sun.setLayoutX(startX);
        sun.setLayoutY(-60); // از بالای صفحه بیاد

        gamePane.getChildren().add(sun);


        TranslateTransition transition = new TranslateTransition(Duration.seconds(10), sun);
        transition.setToY(endY + 60); // چون از y=-60 شروع شده باید جمع بشه
        transition.play();

        PauseTransition hideAfterDelay = new PauseTransition(Duration.seconds(20));
        hideAfterDelay.setOnFinished(e -> gamePane.getChildren().remove(sun));
        hideAfterDelay.play();

        sun.setOnMouseClicked(e -> {
            currentSun += 25;
            updateSunCounter();
            gamePane.getChildren().remove(sun);
            hideAfterDelay.stop();
        });

    }

    private void updateSunCounter() {
        sunCounter.setText("🌞 " + currentSun);
    }

}
