package com.example;

import java.sql.*;
import java.util.*;

public class StudentManagementSystem {
    private Connection connection;

    public StudentManagementSystem() {
        try {
            String url = "jdbc:mysql://localhost:3306/student_db";
            String username = "root";
            String password = "krushna";
            connection = DriverManager.getConnection(url, username, password);
            System.out.println("✅ Database connected!");
        } catch (SQLException e) {
            System.out.println("❌ Database connection failed: " + e.getMessage());
        }
    }

    public boolean addStudent(Student student) {
        try {
            String sql = "INSERT INTO student (roll_number, name, grade, age, address) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setInt(1, student.getRollNumber());
            statement.setString(2, student.getName());
            statement.setString(3, student.getGrade());
            statement.setInt(4, student.getAge());
            statement.setString(5, student.getAddress());

            int rowsInserted = statement.executeUpdate();
            statement.close();
            return rowsInserted > 0;
        } catch (SQLException e) {
            System.out.println("❌ Error adding student: " + e.getMessage());
            return false;
        }
    }

    public boolean removeStudent(int rollNumber) {
        try {
            String sql = "DELETE FROM student WHERE roll_number = ?";
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setInt(1, rollNumber);

            int rowsDeleted = statement.executeUpdate();
            statement.close();
            return rowsDeleted > 0;
        } catch (SQLException e) {
            System.out.println("❌ Error removing student: " + e.getMessage());
            return false;
        }
    }

    public Student searchStudent(int rollNumber) {
        try {
            String sql = "SELECT * FROM student WHERE roll_number = ?";
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setInt(1, rollNumber);

            ResultSet result = statement.executeQuery();
            if (result.next()) {
                Student student = new Student(
                        result.getInt("roll_number"),
                        result.getString("name"),
                        result.getString("grade"),
                        result.getInt("age"),
                        result.getString("address")
                );
                statement.close();
                return student;
            }
            statement.close();
            return null;
        } catch (SQLException e) {
            System.out.println("❌ Error searching student: " + e.getMessage());
            return null;
        }
    }

    public List<Student> getAllStudents() {
        List<Student> students = new ArrayList<>();
        try {
            String sql = "SELECT * FROM student";
            Statement statement = connection.createStatement();
            ResultSet result = statement.executeQuery(sql);

            while (result.next()) {
                Student student = new Student(
                        result.getInt("roll_number"),
                        result.getString("name"),
                        result.getString("grade"),
                        result.getInt("age"),
                        result.getString("address")
                );
                students.add(student);
            }
            statement.close();
        } catch (SQLException e) {
            System.out.println("❌ Error getting students: " + e.getMessage());
        }
        return students;
    }

    public boolean updateStudent(Student student) {
        try {
            String sql = "UPDATE student SET name = ?, grade = ?, age = ?, address = ? WHERE roll_number = ?";
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, student.getName());
            statement.setString(2, student.getGrade());
            statement.setInt(3, student.getAge());
            statement.setString(4, student.getAddress());
            statement.setInt(5, student.getRollNumber());

            int rowsUpdated = statement.executeUpdate();
            statement.close();
            return rowsUpdated > 0;
        } catch (SQLException e) {
            System.out.println("❌ Error updating student: " + e.getMessage());
            return false;
        }
    }

    public void closeConnection() {
        try {
            if (connection != null) connection.close();
        } catch (SQLException e) {
            System.out.println("❌ Error closing connection: " + e.getMessage());
        }
    }
}