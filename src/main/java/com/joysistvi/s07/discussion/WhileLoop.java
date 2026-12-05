package com.joysistvi.s07.discussion;

import java.util.Scanner;

public class WhileLoop {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int secret = 10;

        int tries = 0;

        boolean isCorrect = false;

        while (!isCorrect){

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




        }
        System.out.println("Correct! You Guessed it in " + tries + " tries.");
        scanner.close();
    }
}

/*

int i = 0;
        int sum =0;

        while(i < 10  ){

            i++;
            sum += i;
        }
        System.out.println("SUM : " + sum);


int i = 0;

        while (true){
            System.out.println(i + 1 +": Jhim");
            i++;

            if (i > 99){
                break;
            }
        }
 */