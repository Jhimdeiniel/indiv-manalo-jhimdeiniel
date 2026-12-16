package com.joysistvi.s17.discussion;

public class Main {

    public static void main(String[] args) {
        // Invoke an enum values

        System.out.println(Day.FRIDAY);
        System.out.println(Role.TRAINEE);


        int role = 2;

        if(role == 1){
            System.out.println(Role.TRAINEE);
        }else if (role == 2){
            System.out.println(Role.TRAINER);
        }else if (role == 3){
            System.out.println(Role.ADMIN);
        }else {
            System.out.println("Invalid Credential");
        }
    }

    // enum inside the class
    enum Role{
        TRAINEE,
        TRAINER,
        ADMIN,

    }
}
