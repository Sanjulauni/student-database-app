package com.studentapp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class StudentDAO {

    // CREATE: Add a new student to the database [cite: 49]
    public void addStudent(String name, int age) {
        String sql = "INSERT INTO students(name, age) VALUES(?, ?)"; // Parameterized query
        
        // Use try-with-resources for automatic closing [cite: 81]
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, name);
            pstmt.setInt(2, age);
            
            int rowsAffected = pstmt.executeUpdate();
            System.out.println(rowsAffected + " student record inserted successfully.");
            
        } catch (SQLException e) {
            handleSQLException(e);
        }
    }

    // READ: Display all students [cite: 52]
    public void getAllStudents() {
        String sql = "SELECT * FROM students";
        
        try (Connection conn = DatabaseUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) { // Use executeQuery for SELECT [cite: 53]
            
            System.out.println("\n--- Student List ---");
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                int age = rs.getInt("age");
                System.out.println("ID: " + id + ", Name: " + name + ", Age: " + age);
            }
            System.out.println("--------------------\n");
            
        } catch (SQLException e) {
            handleSQLException(e);
        }
    }

    // UPDATE: Update a student's age by their ID [cite: 55]
    public void updateStudentAge(int id, int newAge) {
        String sql = "UPDATE students SET age = ? WHERE id = ?";
        
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
             
            pstmt.setInt(1, newAge);
            pstmt.setInt(2, id);
            
            int rowsAffected = pstmt.executeUpdate(); // Use executeUpdate for UPDATE [cite: 56]
            if (rowsAffected > 0) {
                System.out.println("Student with ID " + id + " was updated successfully.");
            } else {
                System.out.println("No student found with ID " + id + ".");
            }
            
        } catch (SQLException e) {
            handleSQLException(e);
        }
    }

    // DELETE: Remove a student by their ID
    public void deleteStudent(int id) {
        String sql = "DELETE FROM students WHERE id = ?";
        
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
             
            pstmt.setInt(1, id);
            
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Student with ID " + id + " was deleted successfully.");
            } else {
                System.out.println("No student found with ID " + id + ".");
            }
            
        } catch (SQLException e) {
            handleSQLException(e);
        }
    }
    
    // Helper method for proper exception handling [cite: 76]
    private void handleSQLException(SQLException e) {
        System.out.println("Database Error:");
        System.out.println("Error: " + e.getMessage() + "[cite: 78]");
        System.out.println("SQL State: " + e.getSQLState() + "[cite: 78]");
        System.out.println("Error Code: " + e.getErrorCode() + "[cite: 78]");
        e.printStackTrace();
    }
}