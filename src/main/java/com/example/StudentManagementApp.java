package com.example;

import java.util.*;

public class StudentManagementApp {
    private StudentManagementSystem system;
    private Scanner scanner;

    public StudentManagementApp() {
        system = new StudentManagementSystem();
        scanner = new Scanner(System.in);
    }

    public void start() {
        System.out.println("🎓 WELCOME TO STUDENT MANAGEMENT SYSTEM 🎓");

        while (true) {
            showMenu();
            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1: addStudent(); break;
                case 2: removeStudent(); break;
                case 3: searchStudent(); break;
                case 4: displayAllStudents(); break;
                case 5: updateStudent(); break;
                case 6:
                    system.closeConnection();
                    System.out.println("👋 Thank you for using Student Management System!");
                    return;
                default:
                    System.out.println("❌ Invalid choice! Please try again.");
            }
        }
    }

    private void showMenu() {
        System.out.println("\n📋 MAIN MENU:");
        System.out.println("1. Add Student");
        System.out.println("2. Remove Student");
        System.out.println("3. Search Student");
        System.out.println("4. Display All Students");
        System.out.println("5. Update Student");
        System.out.println("6. Exit");
        System.out.println("====================");
    }

    private void addStudent() {
        System.out.println("\n➕ ADD NEW STUDENT:");
        int rollNumber = getIntInput("Enter Roll Number: ");
        String name = getStringInput("Enter Name: ");
        String grade = getStringInput("Enter Grade: ");
        int age = getIntInput("Enter Age: ");
        String address = getStringInput("Enter Address: ");

        if (name.isEmpty() || grade.isEmpty() || address.isEmpty()) {
            System.out.println("❌ All fields are required!");
            return;
        }

        Student student = new Student(rollNumber, name, grade, age, address);
        if (system.addStudent(student)) {
            System.out.println("✅ Student added successfully!");
        } else {
            System.out.println("❌ Failed to add student!");
        }
    }

    private void removeStudent() {
        System.out.println("\n🗑️ REMOVE STUDENT:");
        int rollNumber = getIntInput("Enter Roll Number to remove: ");
        if (system.removeStudent(rollNumber)) {
            System.out.println("✅ Student removed successfully!");
        } else {
            System.out.println("❌ Student not found!");
        }
    }

    private void searchStudent() {
        System.out.println("\n🔍 SEARCH STUDENT:");
        int rollNumber = getIntInput("Enter Roll Number to search: ");
        Student student = system.searchStudent(rollNumber);
        if (student != null) {
            System.out.println("✅ Student found:");
            System.out.println(student);
        } else {
            System.out.println("❌ Student not found!");
        }
    }

    private void displayAllStudents() {
        System.out.println("\n📚 ALL STUDENTS:");
        List<Student> students = system.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("❌ No students found!");
        } else {
            for (Student student : students) {
                System.out.println(student);
            }
            System.out.println("Total students: " + students.size());
        }
    }

    private void updateStudent() {
        System.out.println("\n✏️ UPDATE STUDENT:");
        int rollNumber = getIntInput("Enter Roll Number to update: ");
        Student existingStudent = system.searchStudent(rollNumber);
        if (existingStudent == null) {
            System.out.println("❌ Student not found!");
            return;
        }

        System.out.println("Current details: " + existingStudent);
        System.out.println("Enter new details (press Enter to keep current value):");

        String name = getStringInput("Enter Name [" + existingStudent.getName() + "]: ");
        String grade = getStringInput("Enter Grade [" + existingStudent.getGrade() + "]: ");
        String ageInput = scanner.nextLine();
        String address = getStringInput("Enter Address [" + existingStudent.getAddress() + "]: ");

        if (!name.isEmpty()) existingStudent.setName(name);
        if (!grade.isEmpty()) existingStudent.setGrade(grade);
        if (!ageInput.isEmpty()) existingStudent.setAge(Integer.parseInt(ageInput));
        if (!address.isEmpty()) existingStudent.setAddress(address);

        if (system.updateStudent(existingStudent)) {
            System.out.println("✅ Student updated successfully!");
        } else {
            System.out.println("❌ Failed to update student!");
        }
    }

    private int getIntInput(String message) {
        while (true) {
            try {
                System.out.print(message);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("❌ Please enter a valid number!");
            }
        }
    }

    private String getStringInput(String message) {
        System.out.print(message);
        return scanner.nextLine().trim();
    }

    public static void main(String[] args) {
        StudentManagementApp app = new StudentManagementApp();
        app.start();
    }
}