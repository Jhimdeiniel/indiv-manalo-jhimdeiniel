package com.joysistvi.s04.activity;

public class ExpenseCalculator_Activity {

    public static void main(String[] args) {
        //design

        String dis1 = "=========================================";
        String dis2 = "-----------------------------------------";

        double income = 50000.0;
        double foodAllowance = 30.0;
        double transportation = 5.0;
        double rent = 9.0;
        double utilityBill = 7.0;

        double totalPercentage = foodAllowance + transportation + rent + utilityBill;
        double totalExpenses = income * (totalPercentage / 100.0);
        double remainingBalance = income - totalExpenses;

        System.out.println(dis1);
        System.out.println("         EXPENSE TRACKER PROGRAM         ");
        System.out.println(dis1);
        System.out.printf("TOTAL INCOME     : %.2f%n", income);
        System.out.println(dis2);
        System.out.printf("Food Allowance   : %.1f %%%n", foodAllowance);
        System.out.printf("Transportation   : %.1f %%%n", transportation);
        System.out.printf("Rent             : %.1f %%%n", rent);
        System.out.printf("Utility Bill     : %.1f %%%n", utilityBill);
        System.out.println(dis2);
        System.out.printf("REMAINING BALANCE: %.2f%n", remainingBalance);
        System.out.println(dis1);
    }
}
