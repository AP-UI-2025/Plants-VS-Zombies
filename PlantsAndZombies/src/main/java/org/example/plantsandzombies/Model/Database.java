package org.example.plantsandzombies.Model;

import java.sql.*;

import static java.sql.DriverManager.getConnection;

public class Database {
    private static final String URL = "jdbc:mysql://localhost:3306/plants_users";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static Connection connect() throws SQLException {
        return getConnection(URL, USER, PASSWORD);
    }
}