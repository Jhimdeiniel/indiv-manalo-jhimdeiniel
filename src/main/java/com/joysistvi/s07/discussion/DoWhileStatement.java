package com.joysistvi.s07.discussion;

import java.util.Scanner;

public class DoWhileStatement {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int choice;
       do {
           System.out.println("\n*** ATM MENU ***");
           System.out.println("1. Check Balance");
           System.out.println("2. Withdraw");
           System.out.println("3. Deposit");
           System.out.println("0. Exit");

           System.out.print("Enter your choice: ");

           choice = scanner.nextInt();

           String message = switch (choice) {
               case 1 -> "BALANCE : ";
               case 2 -> "Withdraw selected";
               case 3 -> "Deposit selected";
               case 0 -> "Exiting ....... Thank You";
               default -> "Invalid Option";

           };
           System.out.println(message);

       }while (choice !=0);

        /*Scanner scanner = new Scanner(System.in);

        int secret = 10;

        int tries = 0;

        boolean isCorrect = false;


        do{
            System.out.print("Guess the number: ");
            int guess = scanner.nextInt();
            tries++;

            if (guess == secret){
                isCorrect = true;
            } else if (guess <= secret) {
                System.out.println("To Low! Try Again.");
            }else {
                System.out.println("Too High! Try Again.");
            }
        }while (!isCorrect);

           System.out.println("Correct! You Guessed it in " + tries + " tries.");
        scanner.close();
        }*/

    }
}
