package com.joysistvi.s03.discussion;

public class ArithmeticOperator {

    public static void main(String[] args) {

        // + - * / %
        //increment

        int x = 20;
        int y = 45;

        int sum = x + y;

        System.out.println("The sum of two numbers is " + sum);

        System.out.println(x + y);
        System.out.println(x - y);
        System.out.println(x * y);
        System.out.println(y / x);
        System.out.println(y % x);

        //Print formatted
        String name = "Winter";
        int age = 30;
        float grade = 99.56565f;
        System.out.printf("Hi %s, age %d, grade: %.2f", name, age, grade);
    }
}
