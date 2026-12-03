
package com.joysistvi.s02.activity;

public class DataType_Activity {

    public static void main(String[] args) {

        // Boolean
        boolean isActive = false;

        // Character
        char middleInitial = 'B';

        // Byte
        byte age = 22;

        // Short
        short birthYear = 2003;

        // Integer
        int height = 155;

        // Long
        long contactNumber = 9632946486L;

        // Float
        float weight = 60.5f;

        // Double
        double gwa = 1.50;

        // Price (Float)
        float price = 99.99f;

        // String
        String name = "Jhim Deiniel Manalo";
        String course = "Bachelor of Science in Computer Science";
        String hobby = "Coding and learning new technologies";

        // Display Introduction
        System.out.println("===== SELF INTRODUCTION =====");
        System.out.println("Name: " + name);
        System.out.println("Middle Initial: " + middleInitial);
        System.out.println("Age: " + age);
        System.out.println("Birth Year: " + birthYear);
        System.out.println("Height: " + height + " cm");
        System.out.println("Contact Number: " + contactNumber);
        System.out.println("Weight: " + weight + " kg");
        System.out.println("GWA: " + gwa);
        System.out.println("Price: " + price);
        System.out.println("Course Graduated: " + course);
        System.out.println("Hobby: " + hobby);
        System.out.println("Active Student: " + isActive);

    }
}