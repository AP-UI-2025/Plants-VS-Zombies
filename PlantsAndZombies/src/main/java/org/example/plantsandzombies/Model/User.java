package org.example.plantsandzombies.Model;

public class User {
    private String username;
    private String password;
    private int id;
    int age;
    String email;

    public User(String username, String password, int id, int age, String email) {
        this.username = username;
        this.password = password;
        this.id = id;
        this.age = age;
        this.email = email;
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
}
