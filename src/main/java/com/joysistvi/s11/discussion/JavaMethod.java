package com.joysistvi.s11.discussion;



public class JavaMethod {

    // Syntax

    /*
        returnType methodName(Parameters){

     */

    public static void main(String[] args) {

        greet("Summer");
        sum(1,2);
        System.out.println(getAve(98,78,88));

    }


    static void print(String word){
        System.out.println(word);
    }

    static void greet(String name){
        print("Hello, " + name);

    }

    static int sum (int a, int b){
        return a + b;
    }

    static double getAve(double grade1, double grade2, double grade3){
        double sum = grade1 + grade2 + grade3;
        double ave = sum / 3;
        System.out.print("AVERAGE : ");
        return ave;
    }

}
