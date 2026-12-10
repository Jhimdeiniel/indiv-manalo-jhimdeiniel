
package com.joysistvi.s12.discussion;

import java.util.Scanner;

public class LoadRegistrationCLI {

    // Shared Scanner
    static Scanner scanner = new Scanner(System.in);

    // ==========================================
    // 1. DIAL USSD CODE
    // ==========================================
    static void dialUssdCode() {

        System.out.println("Dial *143# to access Globe Services");
        System.out.print("Enter USSD Code: ");

        String ussdCode = scanner.nextLine().trim();

        if (!ussdCode.equals("*143#")) {
            System.out.println("Invalid USSD code.");
            return;
        }

        promptMainMenu();
    }

    // ==========================================
    // 2. MAIN MENU
    // ==========================================
    static void promptMainMenu() {

        boolean running = true;

        while (running) {

            clearScreen();

            System.out.println("\n        * Load Registration *");
            System.out.println("    [1] Go+");
            System.out.println("    [2] Go");
            System.out.println("    [3] GoEXTRA");
            System.out.println("    [4] UNLI 5G");
            System.out.println("    [5] ALLNET");
            System.out.println("    [0] Exit");

            int mainChoice = getInput("Enter a choice: ");

            switch (mainChoice) {

                case 1 -> goPlusPromo();

                case 2 -> goPromo();

                case 3 -> goExtraPromo();

                case 4 -> unli5GPromo();

                case 5 -> allNetPromo();

                case 0 -> {
                    running = false;
                    System.out.println("\nThank you for using Globe Services!");
                }

                default ->
                        System.out.println("Invalid Input. Please try again.");
            }
        }
    }

    // ==========================================
    // 3. GO+ PROMOS
    // ==========================================
    static void goPlusPromo() {

        boolean running = true;

        while (running) {

            clearScreen();

            System.out.println("\n        *** Go+ Promos ***");
            System.out.println("    [1] Go+99");
            System.out.println("    [2] Go+129");
            System.out.println("    [3] Go+149");
            System.out.println("    [4] Back");
            System.out.println("    [0] Exit");

            int goPlusSubChoice = getInput("Enter a choice: ");

            switch (goPlusSubChoice) {

                case 1 -> {
                    promoDetailsMenu("Go+99", 8, 8);
                    running = false;
                }

                case 2 -> {
                    promoDetailsMenu("Go+129", 16, 16);
                    running = false;
                }

                case 3 -> {
                    promoDetailsMenu("Go+149", 32, 32);
                    running = false;
                }

                case 4 -> running = false;

                case 0 -> {
                    System.out.println("\nThank you for using Globe Services!");
                    System.exit(0);
                }

                default ->
                        System.out.println("Invalid Input. Please try again.");
            }
        }
    }

    // ==========================================
    // 4. GO PROMOS
    // ==========================================
    static void goPromo() {

        boolean running = true;

        while (running) {

            clearScreen();

            System.out.println("\n        *** Go Promos ***");
            System.out.println("    [1] Go50");
            System.out.println("    [2] Go90");
            System.out.println("    [3] Go120");
            System.out.println("    [4] Back");
            System.out.println("    [0] Exit");

            int goSubChoice = getInput("Enter a choice: ");

            switch (goSubChoice) {

                case 1 -> {
                    promoDetailsMenu("Go50", 5, 3);
                    running = false;
                }

                case 2 -> {
                    promoDetailsMenu("Go90", 8, 5);
                    running = false;
                }

                case 3 -> {
                    promoDetailsMenu("Go120", 12, 8);
                    running = false;
                }

                case 4 -> running = false;

                case 0 -> {
                    System.out.println("\nThank you for using Globe Services!");
                    System.exit(0);
                }

                default ->
                        System.out.println("Invalid Input. Please try again.");
            }
        }
    }

    // ==========================================
    // 5. GOEXTRA PROMOS
    // ==========================================
    static void goExtraPromo() {

        boolean running = true;

        while (running) {

            clearScreen();

            System.out.println("\n        *** GoEXTRA Promos ***");
            System.out.println("    [1] GoEXTRA99");
            System.out.println("    [2] GoEXTRA129");
            System.out.println("    [3] GoEXTRA149");
            System.out.println("    [4] Back");
            System.out.println("    [0] Exit");

            int choice = getInput("Enter a choice: ");

            switch (choice) {

                case 1 -> {
                    promoDetailsMenu("GoEXTRA99", 0, 0);
                    running = false;
                }

                case 2 -> {
                    promoDetailsMenu("GoEXTRA129", 0, 0);
                    running = false;
                }

                case 3 -> {
                    promoDetailsMenu("GoEXTRA149", 0, 0);
                    running = false;
                }

                case 4 -> running = false;

                case 0 -> {
                    System.out.println("\nThank you for using Globe Services!");
                    System.exit(0);
                }

                default ->
                        System.out.println("Invalid Input. Please try again.");
            }
        }
    }

    // ==========================================
    // 6. UNLI 5G PROMOS
    // ==========================================
    static void unli5GPromo() {

        boolean running = true;

        while (running) {

            clearScreen();

            System.out.println("\n        *** UNLI 5G Promos ***");
            System.out.println("    [1] UNLI 5G 99");
            System.out.println("    [2] UNLI 5G 149");
            System.out.println("    [3] UNLI 5G 199");
            System.out.println("    [4] Back");
            System.out.println("    [0] Exit");

            int choice = getInput("Enter a choice: ");

            switch (choice) {

                case 1 -> {
                    promoDetailsMenu("UNLI 5G 99", 0, 0);
                    running = false;
                }

                case 2 -> {
                    promoDetailsMenu("UNLI 5G 149", 0, 0);
                    running = false;
                }

                case 3 -> {
                    promoDetailsMenu("UNLI 5G 199", 0, 0);
                    running = false;
                }

                case 4 -> running = false;

                case 0 -> {
                    System.out.println("\nThank you for using Globe Services!");
                    System.exit(0);
                }

                default ->
                        System.out.println("Invalid Input. Please try again.");
            }
        }
    }

    // ==========================================
    // 7. ALLNET PROMOS
    // ==========================================
    static void allNetPromo() {

        boolean running = true;

        while (running) {

            clearScreen();

            System.out.println("\n        *** ALLNET Promos ***");
            System.out.println("    [1] ALLNET99");
            System.out.println("    [2] ALLNET149");
            System.out.println("    [3] ALLNET199");
            System.out.println("    [4] Back");
            System.out.println("    [0] Exit");

            int choice = getInput("Enter a choice: ");

            switch (choice) {

                case 1 -> {
                    promoDetailsMenu("ALLNET99", 0, 0);
                    running = false;
                }

                case 2 -> {
                    promoDetailsMenu("ALLNET149", 0, 0);
                    running = false;
                }

                case 3 -> {
                    promoDetailsMenu("ALLNET199", 0, 0);
                    running = false;
                }

                case 4 -> running = false;

                case 0 -> {
                    System.out.println("\nThank you for using Globe Services!");
                    System.exit(0);
                }

                default ->
                        System.out.println("Invalid Input. Please try again.");
            }
        }
    }

    // ==========================================
    // 8. PROMO DETAILS MENU
    // ==========================================
    static void promoDetailsMenu(String selectedPromo, int gb, int freeGb) {

        boolean running = true;

        while (running) {

            clearScreen();

            System.out.println("\n        *** " + selectedPromo + " Promo ***");

            if (gb > 0 || freeGb > 0) {
                System.out.println("-> Get " + gb + " GB for all sites + " + freeGb + " GB.");
            } else {
                System.out.println("-> Promo details not yet provided.");
            }

            System.out.println("    [1] Subscribe");
            System.out.println("    [2] Exit");

            int actionChoice = getInput("Enter a choice: ");

            switch (actionChoice) {

                case 1 -> {
                    System.out.println("\nYou are now subscribed to " + selectedPromo);
                    running = false;
                    System.exit(0);
                }

                case 2 -> {
                    running = false;
                    System.exit(0);
                }

                default ->
                        System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    // ==========================================
    // 9. INTEGER INPUT VALIDATION
    // ==========================================
    static int getInput(String prompt) {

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

    // ==========================================
    // 10. CLEAR TERMINAL
    // ==========================================
    static void clearScreen() {

        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    // ==========================================
    // 11. MAIN METHOD
    // ==========================================
    public static void main(String[] args) {

        dialUssdCode();

        scanner.close();
    }
}
