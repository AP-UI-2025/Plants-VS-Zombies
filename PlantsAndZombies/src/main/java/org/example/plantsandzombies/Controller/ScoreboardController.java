package org.example.plantsandzombies.Controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import org.example.plantsandzombies.Model.Database;
import org.example.plantsandzombies.Model.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ScoreboardController {
    @FXML
    private TableView<UserScore> scoreTable;
    @FXML
    private TableColumn<UserScore, Integer> rankColumn;
    @FXML
    private TableColumn<UserScore, String> usernameColumn;
    @FXML
    private TableColumn<UserScore, Integer> scoreColumn;
    @FXML
    private TableColumn<UserScore, Integer> winsColumn;
    @FXML
    private TableColumn<UserScore, Integer> lossesColumn;
    @FXML
    private TableColumn<UserScore, Integer> unlockedPlantsColumn;
    @FXML
    private TableColumn<UserScore, Integer> stagesCompletedColumn;

    private User currentUser;

    public void initialize() {
        rankColumn.setCellValueFactory(new PropertyValueFactory<>("rank"));
        usernameColumn.setCellValueFactory(new PropertyValueFactory<>("username"));
        scoreColumn.setCellValueFactory(new PropertyValueFactory<>("score"));
        winsColumn.setCellValueFactory(new PropertyValueFactory<>("wins"));
        lossesColumn.setCellValueFactory(new PropertyValueFactory<>("losses"));
        unlockedPlantsColumn.setCellValueFactory(new PropertyValueFactory<>("unlockedPlantsCount"));
        stagesCompletedColumn.setCellValueFactory(new PropertyValueFactory<>("stagesCompleted"));

        loadScoreboardData();
    }

    public void setUser(User user) {
        this.currentUser = user;
    }

    private void loadScoreboardData() {
        List<UserScore> scores = new ArrayList<>();

        try (Connection conn = Database.connect()) {
            PreparedStatement stmt = conn.prepareStatement(
                    "SELECT id, username, score, wins, losses, unlocked_plants, stages_completed FROM users ORDER BY score DESC");
            ResultSet rs = stmt.executeQuery();

            int rank = 1;
            while (rs.next()) {
                String unlockedPlants = rs.getString("unlocked_plants");
                int plantCount = unlockedPlants != null ? unlockedPlants.split(",").length : 0;

                UserScore userScore = new UserScore(
                        rank++,
                        rs.getString("username"),
                        rs.getInt("score"),
                        rs.getInt("wins"),
                        rs.getInt("losses"),
                        plantCount,
                        rs.getInt("stages_completed"),
                        rs.getInt("id") == (currentUser != null ? currentUser.getId() : -1)
                );
                scores.add(userScore);
            }

            ObservableList<UserScore> data = FXCollections.observableArrayList(scores);
            scoreTable.setItems(data);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static class UserScore {
        private final int rank;
        private final String username;
        private final int score;
        private final int wins;
        private final int losses;
        private final int unlockedPlantsCount;
        private final int stagesCompleted;
        private final boolean isCurrentUser;

        public UserScore(int rank, String username, int score, int wins, int losses,
                         int unlockedPlantsCount, int stagesCompleted, boolean isCurrentUser) {
            this.rank = rank;
            this.username = username;
            this.score = score;
            this.wins = wins;
            this.losses = losses;
            this.unlockedPlantsCount = unlockedPlantsCount;
            this.stagesCompleted = stagesCompleted;
            this.isCurrentUser = isCurrentUser;
        }

        public int getRank() { return rank; }
        public String getUsername() { return username; }
        public int getScore() { return score; }
        public int getWins() { return wins; }
        public int getLosses() { return losses; }
        public int getUnlockedPlantsCount() { return unlockedPlantsCount; }
        public int getStagesCompleted() { return stagesCompleted; }
        public boolean isIsCurrentUser() { return isCurrentUser; }
    }
}