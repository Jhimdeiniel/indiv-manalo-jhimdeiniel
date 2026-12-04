package com.joysistvi.s05.activity;

public class AgeCategorizer_Activity {

    public static void main(String[] args) {

        int age = 100;

        String category = "";
        String invalid = "Invalid Age";

        String design = "=========================================";

        System.out.println(design);
        System.out.println("        AGE CATEGORIZER ACTIVITY");
        System.out.println(design);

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
        System.out.println(design);
    }
}
