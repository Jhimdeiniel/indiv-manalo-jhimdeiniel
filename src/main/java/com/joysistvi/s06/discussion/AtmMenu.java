package com.joysistvi.s06.discussion;

import java.util.Scanner;

public class AtmMenu {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int balance = 100;
        System.out.println("*** ATM MENU ***");
        System.out.println("1. Check Balance");
        System.out.println("2. Withdraw");
        System.out.println("3. Deposit");
        System.out.println("0. Exit");

        System.out.print("Enter your choice: ");
        int choice = scanner.nextInt();

        String message = switch (choice){
            case 1 -> "BALANCE : " + balance;
            case 2 -> "Withdraw selected";
            case 3 -> "Deposit selected";
            case 0 -> "Exiting ....... Thank You";
            default -> "Invalid Option";

        };
        System.out.println(message);


    }
}
