package org.example.plantsandzombies.Model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {
    private static final String URL = "jdbc:mysql://localhost:3306/plants_users";
    private static final String USER = "root";
    private static final String PASSWORD = ""; // اگه رمز گذاشتی اینجا بزارش

    public static Connection connect() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}