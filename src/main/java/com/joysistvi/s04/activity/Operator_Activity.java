package com.joysistvi.s04.activity;

public class Operator_Activity {

    public static void main(String[] args) {
        // DESIGN
        String design1 = "================================================";
        String design2 = "------------------------------------------------";

        // EVENT ACCESS CHECK (Logical AND &&)
        int age = 20;
        boolean hasValidID = true;
        boolean canEnterEvent = (age >= 18) && hasValidID;
        String accessStatus = canEnterEvent ? "Allowed to enter event" : "Not allowed to enter event";

        // CLASS SCHEDULE CHECK (Logical OR ||)
        boolean isWeekend = false;
        boolean isHoliday = true;
        boolean noClassesToday = isWeekend || isHoliday;
        String classStatus = noClassesToday ? "No classes today" : "Classes today";

        // EXAM EVALUATION (Ternary Operator ? :)
        int score = 82;
        String finalRemark = (score >= 75) ? "Passed" : "Failed";

        // NUMBER COMPARISON (Ternary Operator ? :)
        int num = 45;
        int num2 = 78;
        int largerNumber = (num > num2) ? num : num2;


        System.out.println(design1);
        System.out.println("        JAVA OPERATORS ACTIVITY DASHBOARD");
        System.out.println(design1);
        System.out.println();
        System.out.println("[1] EVENT ACCESS CHECK (Logical AND &&)");
        System.out.println("    Age           : " + age);
        System.out.println("    Has Valid ID  : " + hasValidID);
        System.out.println("    Access Status : " + accessStatus);
        System.out.println(design2);
        System.out.println("[2] CLASS SCHEDULE CHECK (Logical OR ||)");
        System.out.println("    Is Weekend    : " + isWeekend);
        System.out.println("    Is Holiday    : " + isHoliday);
        System.out.println("    Class Status  : " + classStatus);
        System.out.println(design2);
        System.out.println("[3] EXAM EVALUATION (Ternary Operator ? :)");
        System.out.println("    Student Score : " + score);
        System.out.println("    Final Remark  : " + finalRemark);
        System.out.println(design2);
        System.out.println("[4] NUMBER COMPARISON (Ternary Operator ? :)");
        System.out.println("    First Number  : " + num);
        System.out.println("    Second Number : " + num2);
        System.out.println("    Larger Number : " + largerNumber);
        System.out.println();
        System.out.println(design1);
    }
}
