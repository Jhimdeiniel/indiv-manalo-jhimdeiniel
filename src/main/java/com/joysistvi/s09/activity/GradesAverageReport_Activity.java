package com.joysistvi.s09.activity;

import java.util.Scanner;

public class GradesAverageReport_Activity {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);


        System.out.print("Enter number of students: ");
        int numberOfStudents = scanner.nextInt();

        System.out.print("Enter number of subjects: ");
        int numberOfSubjects = scanner.nextInt();

        scanner.nextLine();


        String[] studentNames = new String[numberOfStudents];
        String[] subjectNames = new String[numberOfSubjects];

        double[][] grades = new double[numberOfStudents][numberOfSubjects];


        System.out.println("\nEnter subject names:");

        for (int i = 0; i < numberOfSubjects; i++) {
            System.out.print("Subject " + (i + 1) + ": ");
            subjectNames[i] = scanner.nextLine();
        }


        for (int i = 0; i < numberOfStudents; i++) {

            System.out.print("\nName of Student " + (i + 1) + ": ");
            studentNames[i] = scanner.nextLine();

            System.out.println("Enter grades for each subject:");

            for (int j = 0; j < numberOfSubjects; j++) {

                System.out.print(subjectNames[j] + ": ");
                grades[i][j] = scanner.nextDouble();
            }

            scanner.nextLine();
        }


        System.out.println("\nGrades Report");


        System.out.printf("%-15s", "Student");

        for (int j = 0; j < numberOfSubjects; j++) {
            System.out.printf("%-15s", subjectNames[j]);
        }

        System.out.printf("%-15s%n", "Average");

        
        for (int i = 0; i < numberOfStudents; i++) {

            double total = 0;

            System.out.printf("%-15s", studentNames[i]);

            for (int j = 0; j < numberOfSubjects; j++) {

                System.out.printf("%-15.2f", grades[i][j]);

                total += grades[i][j];
            }

            double average = total / numberOfSubjects;

            System.out.printf("%-15.2f%n", average);
        }

        scanner.close();
    }
}
