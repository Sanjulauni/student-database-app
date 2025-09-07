package com.studentapp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseUtil {
    // Database connection details from your presentation [cite: 44]
    private static final String URL = "jdbc:mysql://localhost:3306/studentdb";
    private static final String USER = "root";
    private static final String PASSWORD = ""; // Default XAMPP password is empty

    // Method to establish and return a connection
    public static Connection getConnection() throws SQLException {
        // Step 1: Load Driver (optional in modern JDBC) [cite: 36]
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found.");
            e.printStackTrace();
            throw new SQLException(e);
        }
        
        // Step 2: Establish Connection [cite: 37]
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}