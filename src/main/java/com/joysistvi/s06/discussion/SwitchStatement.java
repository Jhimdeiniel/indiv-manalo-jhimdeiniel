package com.joysistvi.s06.discussion;

import java.util.Scanner;

public class SwitchStatement {
    public static void main(String[] args) {

        //Scanner -> User Input

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Day : ");
        int day= scanner.nextInt();





        String result = "";

        switch (day){
            case 1:
                result = "Sunday";
                break;
            case 2:
                result = "Monday";
                break;
            case 3:
                result = "Tuesday";
                break;
            case 4:
                result = "Wednesday";
                break;
            case 5:
                result = "Thursday";
                break;
            case 6:
                result = "Friday";
                break;
            case 7:
                result = "Saturday";
                break;
        }

        System.out.println("Day number :"+ day);
        System.out.println("Day name   :" + result);

/*
        int age = 100;

        String category = "";
        String invalid = "Invalid Age";

        String design = "=========================================";

        System.out.println(design);
        System.out.println("        AGE CATEGORIZER ACTIVITY");
        System.out.println(design);


        switch (age){
            case age < 3:
                category = "baby";
                break;
        }

        if (age < 0 || age  > 100){
            System.out.println(invalid);
            System.out.println(design);
            return;
        }

        if (age < 3){
            category = "Baby";
        } else if (age < 13) {
            category = "Child";
        } else if (age < 20) {
            category = "Teenager";
        } else if (age < 30) {
            category ="Young Adult";
        } else if (age < 60) {
            category = "Adult";
        } else if (age <= 100) {
            category = "Senior";
        }

        System.out.println("Age       :" + age);
        System.out.println("Category  :" + category);
        System.out.println(design);*/
    }
}
