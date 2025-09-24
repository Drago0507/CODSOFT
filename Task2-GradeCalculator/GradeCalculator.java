package Tasks;

import java.util.Scanner;

public class GradeCalculator {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("========== STUDENT GRADE CALCULATOR ==========");

        // --- Input: number of subjects ---
        System.out.print("Enter number of subjects: ");
        int subjects = 0;
        if (sc.hasNextInt()) {
            subjects = sc.nextInt();
        } else {
            System.out.println("Invalid input! Please restart and enter a valid number.");
            sc.close();
            return;
        }

        if (subjects <= 0) {
            System.out.println("Number of subjects must be greater than 0.");
            sc.close();
            return;
        }

        int total = 0;

        // --- Input marks with validation ---
        for (int i = 1; i <= subjects; i++) {
            int marks = -1;
            while (marks < 0 || marks > 100) {
                System.out.print("Enter marks for subject " + i + " (0 - 100): ");
                if (sc.hasNextInt()) {
                    marks = sc.nextInt();
                    if (marks < 0 || marks > 100) {
                        System.out.println("⚠️ Invalid marks! Must be between 0 and 100.");
                    }
                } else {
                    System.out.println("⚠️ Invalid input! Please enter a number.");
                    sc.next(); // clear invalid input
                }
            }
            total += marks;
        }

        // --- Calculations ---
        double average = (double) total / subjects;
        String grade;

        if (average >= 90) grade = "A";
        else if (average >= 80) grade = "B";
        else if (average >= 70) grade = "C";
        else if (average >= 60) grade = "D";
        else grade = "F";

        // --- Results Display ---
        System.out.println("\n========== RESULTS ==========");
        System.out.println("Total Marks     : " + total + " / " + (subjects * 100));
        System.out.printf("Average Percent : %.2f%%\n", average);
        System.out.println("Grade Assigned  : " + grade);
        System.out.println("==============================");

        sc.close();
    }
}
