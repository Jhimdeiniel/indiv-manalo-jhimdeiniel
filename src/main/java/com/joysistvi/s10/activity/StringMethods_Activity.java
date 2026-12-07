package com.joysistvi.s10.activity;

import java.util.Arrays;


public class StringMethods_Activity {

    public static void main(String[] args) {



        String text = "CodeGo Java Programming";

        // contains() - Sinusuri kung may nakasaad na salita o teksto sa String.
        System.out.println("contains(): " + text.contains("Java"));

        // endsWith() - Sinusuri kung nagtatapos ang String sa isang partikular na salita.
        System.out.println("endsWith(): " + text.endsWith("Programming"));

        // startsWith() - Sinusuri kung nagsisimula ang String sa isang partikular na salita.
        System.out.println("startsWith(): " + text.startsWith("CodeGo"));

        // indexOf() - Hinahanap ang posisyon ng unang pagkakita sa isang salita o character.
        System.out.println("indexOf(): " + text.indexOf("Java"));

        // trim() - Tinatanggal ang mga sobrang space sa simula at dulo ng String.
        String textWithSpaces = "  CodeGo Java Programming  ";
        System.out.println("trim(): " + textWithSpaces.trim());

        // replace() - Pinapalitan ang isang salita o character ng ibang teksto.
        System.out.println("replace(): " + text.replace("Java", "C++"));

        // toCharArray() - Ginagawang character array ang bawat letra ng String.
        char[] characters = "CodeGo".toCharArray();
        System.out.println("toCharArray(): " + Arrays.toString(characters));

        // valueOf() - Ginagawang String ang isang value tulad ng number.
        System.out.println("valueOf(): " + String.valueOf(42));


    }
}

