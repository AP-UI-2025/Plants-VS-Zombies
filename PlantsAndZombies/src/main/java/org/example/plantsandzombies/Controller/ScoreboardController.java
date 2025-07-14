
package org.example.plantsandzombies.Controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import org.example.plantsandzombies.Model.Database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ScoreboardController {

    @FXML
    private TableView<UserScore> scoreTable;

    @FXML
    private TableColumn<UserScore, String> usernameColumn;

    @FXML
    private TableColumn<UserScore, Integer> scoreColumn;

    public void initialize() {
        usernameColumn.setCellValueFactory(new PropertyValueFactory<>("username"));
        scoreColumn.setCellValueFactory(new PropertyValueFactory<>("score"));

        loadScoresFromDB();
    }

    private void loadScoresFromDB() {
        ObservableList<UserScore> scores = FXCollections.observableArrayList();

        try (Connection conn = Database.connect()) {
            PreparedStatement stmt = conn.prepareStatement("SELECT username, score FROM users ORDER BY score DESC");
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                scores.add(new UserScore(rs.getString("username"), rs.getInt("score")));
            }

            scoreTable.setItems(scores);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // کلاس کمکی برای جدول
    public static class UserScore {
        private final String username;
        private final Integer score;

        public UserScore(String username, Integer score) {
            this.username = username;
            this.score = score;
        }

        public String getUsername() { return username; }
        public Integer getScore() { return score; }
    }
}
