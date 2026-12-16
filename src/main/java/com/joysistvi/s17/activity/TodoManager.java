
package com.joysistvi.s17.activity;

import java.util.Scanner;
import java.util.ArrayList;

public class TodoManager {

    // Scanner para sa user input
    static Scanner scanner = new Scanner(System.in);

    // ArrayList na paglalagyan ng mga tasks
    static ArrayList<String> tasks = new ArrayList<>();

    // Method para kumuha ng valid integer input
    public static int getInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid Input. Please enter a number.");
            }
        }
    }

    // Method para ipakita ang menu
    public static void showMenu() {
        System.out.println("\n--- Todo Manager Menu ---");
        System.out.println("1. Add a task");
        System.out.println("2. View all tasks");
        System.out.println("3. Update a task");
        System.out.println("4. Remove a task");
        System.out.println("5. Clear all tasks");
        System.out.println("0. Exit");
    }

    // Method para magdagdag ng task
    public static void addTask() {
        System.out.print("Enter task: ");
        String task = scanner.nextLine();

        tasks.add(task);

        System.out.println("Task added.");
    }

    // Method para ipakita lahat ng tasks
    public static void viewTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks yet.");
        } else {
            for (int i = 0; i < tasks.size(); i++) {
                System.out.println((i + 1) + ". " + tasks.get(i));
            }
        }
    }

    // Method para i-update ang isang task
    public static void updateTask() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks yet.");
            return;
        }

        viewTasks();

        int taskNumber = getInput("Enter task number to update: ");

        if (taskNumber >= 1 && taskNumber <= tasks.size()) {
            System.out.print("Enter replacement task: ");
            String newTask = scanner.nextLine();

            tasks.set(taskNumber - 1, newTask);

            System.out.println("Task updated.");
        } else {
            System.out.println("Invalid task number.");
        }
    }

    // Method para magtanggal ng task
    public static void removeTask() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks yet.");
            return;
        }

        viewTasks();

        int taskNumber = getInput("Enter task number to remove: ");

        if (taskNumber >= 1 && taskNumber <= tasks.size()) {
            tasks.remove(taskNumber - 1);

            System.out.println("Task removed.");
        } else {
            System.out.println("Invalid task number.");
        }
    }

    // Method para burahin lahat ng tasks
    public static void clearTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks yet.");
        } else {
            tasks.clear();
            System.out.println("All tasks cleared.");
        }
    }

    // Main method
    public static void main(String[] args) {

        int choice;

        do {
            showMenu();

            choice = getInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    addTask();
                    break;

                case 2:
                    viewTasks();
                    break;

                case 3:
                    updateTask();
                    break;

                case 4:
                    removeTask();
                    break;

                case 5:
                    clearTasks();
                    break;

                case 0:
                    System.out.println("Exiting TodoManager. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }

        } while (choice != 0);

        scanner.close();
    }
}
