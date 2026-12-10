package com.joysistvi.s11.discussion;

import java.util.Scanner;

public class AtmMenuMethod {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter Grade : ");
        int grade = scanner.nextInt();

        String remark = getRemarks(grade);
        print("Grade : " + grade);
        print("Remark : " + remark);


    }

    static String getRemarks(int grade){
        String remark = "";

        if (grade >= 90){
            remark = "A";
        } else if (grade >= 80) {
            remark = "B";
        } else if (grade >= 75) {
            remark = "C";
        }else {
             remark = "7";
        }

        return remark;
    }




    static void displayAccess(){
        String role = "";
        if (role.equalsIgnoreCase("ADMIN")){
            System.out.println("Full access: manage users and activities");
        } else {
            System.out.println("Limited access only.");
        }
    }

    static String getAccess() {
        String role = "";
        if (role.equalsIgnoreCase("ADMIN")){
            return "Full access: manage users and activities";
        } else {
            return "Limited access only.";
        }
    }

    static void print(String word){
        System.out.println(word);
    }


    static void displayMenu(){
        print("*** ATM MENU ***");
        print("1. Check Balance");
        print("2. Withdraw");
        print("3. Deposit");
        print("0. Exit");
    }

    static void displayReciept(String name, double amount){

        print("========================");
        print("         RECEIPT");
        print("========================");
        print("Buyer : " + name);
        print("Total Amount : " + amount);
        print("========================");

    }
}
