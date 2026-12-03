
package com.joysistvi.s03.activity;

public class ExpenseCalculator_Activity {

    public static void main(String[] args) {

        // Design
        String dis1 = "=========================================";
        String dis2 = "-----------------------------------------";

        // Monthly Income
        double income = 50000.0;

        // Expense Percentages
        double foodAllowance = 30.0;
        double transportation = 5.0;
        double rent = 9.0;
        double utilityBill = 7.0;

        // Calculations
        double totalPercentage = foodAllowance + transportation + rent + utilityBill;

        double foodAmount = income * (foodAllowance / 100.0);
        double transportationAmount = income * (transportation / 100.0);
        double rentAmount = income * (rent / 100.0);
        double utilityAmount = income * (utilityBill / 100.0);

        double totalExpenses = foodAmount + transportationAmount
                + rentAmount + utilityAmount;

        double remainingBalance = income - totalExpenses;

        // Display Monthly Expense Breakdown
        System.out.println(dis1);
        System.out.println("         MONTHLY EXPENSE BREAKDOWN");
        System.out.println(dis1);

        System.out.printf("Monthly Income       : %.2f%n", income);

        System.out.println(dis2);

        System.out.printf("Food Allowance       : %.1f%%%n", foodAllowance);
        System.out.printf("Transportation       : %.1f%%%n", transportation);
        System.out.printf("Rent                 : %.1f%%%n", rent);
        System.out.printf("Utility Bill         : %.1f%%%n", utilityBill);

        System.out.println(dis2);

        System.out.printf("Total Expenses       : %.2f%n", totalExpenses);
        System.out.printf("Remaining Balance    : %.2f%n", remainingBalance);

        System.out.println(dis1);
    }
}
