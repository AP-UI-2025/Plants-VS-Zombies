package org.example.plantsandzombies.Model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class Player {

    public Player(String username, String password, int id, int age, String email, int score) {
        this.username = username;
        this.password = password;
        this.id = id;
        this.age = age;
        this.email = email;
        this.score = score;
        unlockedPlants.add("Peashooter");
        unlockedPlants.add("Sunflower");
    }
    private String username, password, email;
    private int age, id, score;
    private int dayLevel = 1;
    private int nightLevel = 0;
    private int currentLevel = 0;
    private int currentStage;
    private List<String> unlockedPlants = new ArrayList<>();
    private int wins = 0;
    private int losses = 0;
    private int stagesCompleted = 0;
    private int fogLevel = 0;
    private int poolLevel = 0;

    public int getWins() {
        return wins;
    }

    public void incrementWins() {
        this.wins++;
    }

    public int getLosses() {
        return losses;
    }

    public void incrementLosses() {
        this.losses++;
    }

    public int getStagesCompleted() {
        return stagesCompleted;
    }

    public void setStagesCompleted(int stagesCompleted) {
        this.stagesCompleted = stagesCompleted;
    }



    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }


    public int getHighestLevel(String mode) {
        switch (mode) {
            case "Day":
                return dayLevel;
            case "Night":
                return nightLevel;
            case "Pool":
                return poolLevel;
            case "Fog":
                return fogLevel;
            default:
                return 0;
        }
    }

    public void unlockNextLevel(String mode, int level) {
        if (mode.equals("Day") && level > dayLevel) {
            dayLevel = level;
        } else if (mode.equals("Night") && level > nightLevel) {
            nightLevel = level;
        } else if (mode.equals("Pool") && level > poolLevel) {
            poolLevel = level;
        } else if (mode.equals("Fog") && level > fogLevel) {
            fogLevel = level;
        }
    }


    public void addScore(int points) {
        score += points;
    }

    public int getScore() {
        return score;
    }

    public String getEmail() {
        return email;
    }

    public int getAge() {
        return age;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public int getCurrentLevel() {
        return currentLevel;
    }

    public void setCurrentLevel(int currentLevel) {
        this.currentLevel = currentLevel;
    }

    public List<String> getUnlockedPlants() {
        return unlockedPlants;
    }

    public void unlockPlant(String plantName) {
        if (!unlockedPlants.contains(plantName)) {
            unlockedPlants.add(plantName);
        }
    }

    public int getCurrentStage() {
        return currentStage;
    }


    public String getUnlockedPlantsCSV() {
        return String.join(",", unlockedPlants);
    }


    public void saveProgressToDB() {
        try (Connection conn = Database.connect()) {
            PreparedStatement stmt = conn.prepareStatement(
                    "UPDATE users SET unlocked_plants = ?, score = ?, current_level = ?, " +
                            "day_level = ?, night_level = ?,pool_level = ?, fog_level = ?,  " + // اضافه کردن pool_level
                            "current_stage = ?, wins = ?, losses = ?, stages_completed = ? WHERE id = ?"
            );
            stmt.setString(1, getUnlockedPlantsCSV());
            stmt.setInt(2, getScore());
            stmt.setInt(3, getCurrentLevel());
            stmt.setInt(4, dayLevel);
            stmt.setInt(5, nightLevel);
            stmt.setInt(6, poolLevel);
            stmt.setInt(7, fogLevel);
            stmt.setInt(8, getCurrentStage());
            stmt.setInt(9, getWins());
            stmt.setInt(10, getLosses());
            stmt.setInt(11, getStagesCompleted());
            stmt.setInt(12, getId());

            int rowsUpdated = stmt.executeUpdate();
            if (rowsUpdated == 0) {
                System.err.println("Warning: no rows updated in saveProgressToDB for user " + id);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void loadUserDataFromDB() {
        try (Connection conn = Database.connect()) {
            PreparedStatement stmt = conn.prepareStatement(
                    "SELECT score, current_level, day_level, night_level,pool_level, fog_level,  " +
                            "current_stage, unlocked_plants, wins, losses, stages_completed FROM users WHERE id = ?");
            stmt.setInt(1, this.id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                this.score = rs.getInt("score");
                this.currentLevel = rs.getInt("current_level");
                this.dayLevel = rs.getInt("day_level");
                this.nightLevel = rs.getInt("night_level");
                this.poolLevel = rs.getInt("pool_level");
                this.fogLevel = rs.getInt("fog_level");
                this.currentStage = rs.getInt("current_stage");
                this.wins = rs.getInt("wins");
                this.losses = rs.getInt("losses");
                this.stagesCompleted = rs.getInt("stages_completed");

                String plants = rs.getString("unlocked_plants");
                if (plants != null && !plants.isEmpty()) {
                    this.unlockedPlants = new ArrayList<>(List.of(plants.split(",")));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}


