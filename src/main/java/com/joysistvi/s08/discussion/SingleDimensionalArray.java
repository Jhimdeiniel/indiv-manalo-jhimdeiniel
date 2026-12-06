
package com.joysistvi.s08.discussion;

import java.util.Scanner;

public class SingleDimensionalArray {

    public static void main(String[] args) {
/*
        //          0        1      2       3        4
        String[] cars = {"Sedan", "SUV", "EV", "Pickup", "Van"};

        System.out.println(cars[0]);
        System.out.println(cars.length);

        System.out.println();

        for (int i = 0; i < cars.length; i++){
            System.out.println(cars[i]);
        }

        System.out.println("");

        for(String car : cars){
            System.out.println(car);
        }
*/
        Scanner scanner = new Scanner(System.in);

        int[] numbers = new int[5];


        for (int i = 0; i < numbers.length; i++){
            System.out.print("Enter number #" + (i + 1) + ":  ");
            numbers[i] = scanner.nextInt();
        }

        System.out.println("\nPrinting all the numbers: ");
        for (int number : numbers){
            System.out.println(number + " ");
        }
        scanner.close();
    }
}
