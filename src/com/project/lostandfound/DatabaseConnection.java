package com.project.lostandfound;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    // --- Database details ---
    private static final String URL = "jdbc:mysql://localhost:3306/lostandfound_db";
    private static final String USER = "root";
    private static final String PASSWORD = "2006"; // <-- REMEMBER TO USE YOUR PASSWORD

    /**
     * Establishes and returns a new connection to the database.
     * @return A new Connection object.
     * @throws SQLException if a database access error occurs.
     */
    public static Connection getConnection() throws SQLException {
        try {
            // Ensure the MySQL JDBC driver is loaded
            Class.forName("com.mysql.cj.jdbc.Driver");
            // Create and return a new connection
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            // This is a critical error if the driver is not found
            throw new RuntimeException("MySQL JDBC Driver not found!", e);
        }
    }
}