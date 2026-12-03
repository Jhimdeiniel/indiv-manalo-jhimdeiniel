package com.joysistvi.s02.discussion;

public class DataType {

    public static void main(String[] args) {

        boolean isActive = false;
        char middleInitial = 'B';
        byte num = 100;
        short num2 = 200;
        int num3 = 10_000_000;
        long num4 = 10_000_0000000L;
        float price = 10.676767F;
        double price2 = 67.6767676767;
        String firstName = "Jhim Deiniel";
        String lastName = "Manalo";

        System.out.println("My name is " + firstName + " " +middleInitial + " " + lastName);
        System.out.println(lastName + ", " + firstName + " " + middleInitial);
        System.out.println(isActive);
    }
}
