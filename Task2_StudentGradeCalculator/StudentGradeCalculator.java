package Task2_StudentGradeCalculator;

import java.util.Scanner;

public class StudentGradeCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Student Grade Calculator ===");
        System.out.print("Enter the number of subjects: ");
        int numSubjects = scanner.nextInt();

        while (numSubjects <= 0) {
            System.out.print("Please enter a valid number of subjects (at least 1): ");
            numSubjects = scanner.nextInt();
        }

        int totalMarks = 0;

        for (int i = 1; i <= numSubjects; i++) {
            int marks;
            while (true) {
                System.out.print("Enter marks for Subject " + i + " (0 - 100): ");
                marks = scanner.nextInt();
                if (marks >= 0 && marks <= 100) {
                    break;
                }
                System.out.println("Invalid marks! Please enter a value between 0 and 100.");
            }
            totalMarks += marks;
        }

        double averagePercentage = (double) totalMarks / numSubjects;
        String grade = calculateGrade(averagePercentage);

        System.out.println("\n=== Results ===");
        System.out.println("Total Marks:        " + totalMarks + " / " + (numSubjects * 100));
        System.out.printf("Average Percentage: %.2f%%%n", averagePercentage);
        System.out.println("Grade:              " + grade);

        scanner.close();
    }

    private static String calculateGrade(double percentage) {
        if (percentage >= 90) {
            return "A+";
        } else if (percentage >= 80) {
            return "A";
        } else if (percentage >= 70) {
            return "B";
        } else if (percentage >= 60) {
            return "C";
        } else if (percentage >= 50) {
            return "D";
        } else {
            return "F";
        }
    }
}