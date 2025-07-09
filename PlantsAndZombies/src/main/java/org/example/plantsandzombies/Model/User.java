package org.example.plantsandzombies.Model;

public class User {
    private String username, password, email;
    private int age, id, score;
    private int dayLevel = 1;
    private int nightLevel = 1;

    public User(String username, String password, int id, int age, String email, int score) {
        this.username = username;
        this.password = password;
        this.id = id;
        this.age = age;
        this.email = email;
        this.score = score;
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

    public int getHighestLevel(String mode) {
        return mode.equals("Day") ? dayLevel : nightLevel;
    }

    public void unlockNextLevel(String mode, int level) {
        if (mode.equals("Day") && level > dayLevel) dayLevel = level;
        if (mode.equals("Night") && level > nightLevel) nightLevel = level;
    }

    public void addScore(int points) {
        score += points;
    }

    public int getScore() {
        return score;
    }
}
