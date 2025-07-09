package org.example.plantsandzombies.Model;

import java.util.HashMap;
import java.util.Map;

public class UserDatabase {
    private static Map<String, User> users = new HashMap<>();
    private static int idCounter = 1000;

    public static boolean addUser(String username, String password, int age, String email) {
        if (users.containsKey(username)) return false;
        users.put(username, new User(username, password, idCounter++, age, email, 0));
        return true;
    }

    public static User getUser(String username) {
        return users.get(username);
    }

    public static boolean exists(String username) {
        return users.containsKey(username);
    }
}
