package StudentGrade;

import java.util.Scanner;

public class StudentGradeSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Step 1: Take student's name
        System.out.print("Enter student's name: ");
        String studentName = sc.nextLine();

        // Step 2: Take number of subjects
        System.out.print("Enter number of subjects: ");
        int n = sc.nextInt();
        sc.nextLine(); // consume leftover newline

        int total = 0;

        // Step 3: Input subject names and marks
        for (int i = 0; i < n; i++) {
            System.out.print("Enter name of subject " + (i + 1) + ": ");
            String subject = sc.nextLine();

            System.out.print("Enter marks for " + subject + ": ");
            int marks = sc.nextInt();
            sc.nextLine(); // consume leftover newline

            total += marks;
        }

        // Step 4: Calculate average percentage
        double average = (double) total / n;

        // Step 5: Determine grade
        char grade;
        if (average >= 90) {
            grade = 'A';
        } else if (average >= 80) {
            grade = 'B';
        } else if (average >= 70) {
            grade = 'C';
        } else if (average >= 60) {
            grade = 'D';
        } else if (average >= 50) {
            grade = 'E';
        } else if (average >= 35) {
            grade = 'P';  // Passing grade
        } else {
            grade = 'F';
        }

        // Step 6: Display results
        System.out.println("\n=== Student Report Card ===");
        System.out.println("Student Name     : " + studentName);
        System.out.println("Total Marks      : " + total);
        System.out.println("Average Percentage: " + average + "%");
        System.out.println("Grade            : " + grade);

        sc.close();
    }
}
