package com.joysistvi.s07.activity;

public class MultiplicationTablesNested_Activity {

    public static void main(String[] args) {

        for (int number = 1; number <= 10; number++) {

            System.out.println("Multiplication Table of " + number);

            for (int multiplier = 1; multiplier <= 10; multiplier++) {

                System.out.println(number + " x " + multiplier + " = "
                        + (number * multiplier));

            }

            System.out.println();
        }
    }
}
