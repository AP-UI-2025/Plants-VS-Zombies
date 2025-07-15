package org.example.plantsandzombies.Model;

import java.sql.*;

import static java.sql.DriverManager.getConnection;

public class Database {
    private static final String URL = "jdbc:mysql://localhost:3306/plantsvszombiesdb";
    private static final String USER = "root";
    private static final String PASSWORD = "mahdis";

    public static Connection connect() throws SQLException {
        return getConnection(URL, USER, PASSWORD);
    }
}