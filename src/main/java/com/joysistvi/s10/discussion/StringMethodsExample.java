package com.joysistvi.s10.discussion;

import java.util.Arrays;
import java.util.Scanner;

public class StringMethodsExample {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String text = "CodeGo Java Programming";

        // 1. contains() - Sinusuri kung may nakasaad na salita o teksto sa String.
        System.out.println("contains(): " + text.contains("Java"));

        // 2. endsWith() - Sinusuri kung nagtatapos ang String sa isang partikular na salita.
        System.out.println("endsWith(): " + text.endsWith("Programming"));

        // 3. startsWith() - Sinusuri kung nagsisimula ang String sa isang partikular na salita.
        System.out.println("startsWith(): " + text.startsWith("CodeGo"));

        // 4. indexOf() - Hinahanap ang posisyon ng unang pagkakita sa isang salita o character.
        System.out.println("indexOf(): " + text.indexOf("Java"));

        // 5. trim() - Tinatanggal ang mga sobrang space sa simula at dulo ng String.
        String textWithSpaces = "  CodeGo Java Programming  ";
        System.out.println("trim(): " + textWithSpaces.trim());

        // 6. replace() - Pinapalitan ang isang salita o character ng ibang teksto.
        System.out.println("replace(): " + text.replace("Java", "C++"));

        // 7. toCharArray() - Ginagawang character array ang bawat letra ng String.
        char[] characters = "CodeGo".toCharArray();
        System.out.println("toCharArray(): " + Arrays.toString(characters));

        // 8. valueOf() - Ginagawang String ang isang value tulad ng number.
        System.out.println("valueOf(): " + String.valueOf(42));



    /*    // replace() method

        *//*System.out.println();
        String fullName = "(Surname, First Name, Middle Initial)";
        String firstName = "";
        String middleInitial = "";
        String lastName = "";

        System.out.println("ENTER YOUR FULL NAME : " + fullName);

        System.out.println();
        System.out.print("First Name     : " );
        firstName = scanner.nextLine();
        fullName = fullName.replace("First Name,", firstName);

        System.out.print("Middle Initial : ");
        middleInitial = scanner.nextLine();
        fullName = fullName.replace("Middle Initial)", middleInitial);

        System.out.print("Last Name      : " );
        lastName = scanner.nextLine();
        fullName = fullName.replace("(Surname",lastName);

        System.out.println();
        System.out.println("PLEASE VERIFY YOUR FULL NAME : " + fullName.toUpperCase());*//*


        // valueOf() method

        int number =  10;

        System.out.print("Not String Converted : ");
        System.out.println(number + 10);

        String converted = String.valueOf(number);
        System.out.print("String Converted : ");
        System.out.println(converted + 10);
*/


    }
}
