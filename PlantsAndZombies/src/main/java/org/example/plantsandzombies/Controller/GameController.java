package org.example.plantsandzombies.Controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import org.example.plantsandzombies.Model.User;

import java.io.IOException;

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

    public void setUser(User user) {
        this.currentUser = user;
    }

    @FXML
    public void initialize() {
        initGrid();
        sunCounter.setText("🌞 100");
    }

    private void initGrid() {
        int rows = 5;
        int cols = 9;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                String color = (i + j) % 2 == 0 ? "green" : "#006400";
                javafx.scene.layout.Pane cell = new javafx.scene.layout.Pane();
                cell.setStyle("-fx-background-color: " + color + "; -fx-border-color: #567d46;");
                cell.setPrefSize(80, 100);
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

}
