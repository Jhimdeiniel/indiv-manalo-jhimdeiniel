
package com.joysistvi.s10.discussion;

import java.util.Scanner;

public class LoginProgram {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String registeredEmail = "manalojhim8@gmail.com";
        String registeredPin = "1234";

        int attempts = 0;
        int maxAttempts = 3;
        boolean isLoggedIn = false;

        System.out.println("================================");
        System.out.println("         CODEGO LOGIN           ");
        System.out.println("================================");

        while (attempts < maxAttempts && !isLoggedIn) {

            System.out.println("\n---------- LOGIN ---------------");

            System.out.print("Enter email: ");
            String email = scanner.nextLine();

            System.out.print("Enter 4-digit PIN: ");
            String pin = scanner.nextLine();

            System.out.println("--------------------------------");

            if (email.equals(registeredEmail) && pin.equals(registeredPin)) {

                System.out.println("\n================================");
                System.out.println("       LOGIN SUCCESSFUL!        ");
                System.out.println("================================");
                System.out.println("Welcome to CodeGo!");

                isLoggedIn = true;

            } else {

                attempts++;

                if (attempts < maxAttempts) {

                    System.out.println("\n[!] Invalid email or PIN.");
                    System.out.println("Attempts remaining: " + (maxAttempts - attempts));

                } else {

                    System.out.println("\n================================");
                    System.out.println("        ACCOUNT BLOCKED         ");
                    System.out.println("================================");
                    System.out.println(
                            "Your account was blocked due to");
                    System.out.println(
                            "multiple failed login attempts.");
                    System.out.println(
                            "Please wait 24 hours before");
                    System.out.println(
                            "trying again.");
                    System.out.println("================================");
                }
            }
        }

        scanner.close();
    }
}
