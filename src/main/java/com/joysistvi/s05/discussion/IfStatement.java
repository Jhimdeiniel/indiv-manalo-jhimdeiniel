package com.joysistvi.s05.discussion;

import java.util.Scanner;

public class IfStatement {

    public static void main(String[] args) {

        //Program that identifies if the grade equivalent letter

        Scanner scanner = new Scanner(System.in);

        System.out.print("ENTER GRADE : ");

        int grade = scanner.nextInt();

        String result = "";

        if (grade < 0 || grade > 100) {
            System.out.println("Invalid Grade");
            return;
        }

        if (grade >= 90) {
            result = "A";
        } else if (grade >= 80) {
            result = "B";
        } else if (grade >= 75) {
            result = "C";
        } else {
            result = "F";
        }
        System.out.println("GRADE REMARKS : " + result);















/*
        int grade = 100;

        String result = "";
        //nested if statement
        if (grade >= 0 && grade <= 100) {
            if (grade >= 90) {
                result = "A";
            } else if (grade >= 80) {
                result = "B";
            } else if (grade >= 75) {
                result = "C";
            } else {
                result = "F";
            }
            System.out.println("GRADE : " + result);
        }else{
            System.out.println("Invalid Grade");
        }
*/

        /*

        int num = 50, num2 = 24;
        int x;

        if (num > num2){
            x = num;
        }else {
            x  = num2;
        }
        System.out.println(x);





        //simple if
        int x = -10;

        String result = "";

        if (x < 0) {
            result = "Negative";
        } else {
            result = "Positive";
        }

        System.out.println(result);
        */
    }
}
