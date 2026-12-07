
package com.joysistvi.s10.activity;

import java.util.Scanner;

public class StringMethods_Activity {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int choice;

        do {

            // MAIN MENU
            System.out.println("\n==================================");
            System.out.println("       JAVA STRING METHODS");
            System.out.println("==================================");
            System.out.println("[1] replace()");
            System.out.println("[2] valueOf()");
            System.out.println("[3] contains()");
            System.out.println("[4] endsWith()");
            System.out.println("[5] startsWith()");
            System.out.println("[6] indexOf()");
            System.out.println("[7] toCharArray()");
            System.out.println("[0] Exit Program");
            System.out.println("==================================");

            System.out.print("SELECT A STRING METHOD: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            System.out.println();

            switch (choice) {

                // 1. replace() METHOD
                case 1: {

                    System.out.println("===== replace() METHOD =====");

                    String fullName = "(Surname, First Name, Middle Initial)";

                    System.out.println("ENTER YOUR FULL NAME: " + fullName);
                    System.out.println();

                    System.out.print("First Name     : ");
                    String firstName = scanner.nextLine();

                    System.out.print("Middle Initial : ");
                    String middleInitial = scanner.nextLine();

                    System.out.print("Last Name      : ");
                    String lastName = scanner.nextLine();

                    fullName = fullName.replace("Surname", lastName);
                    fullName = fullName.replace("First Name", firstName);
                    fullName = fullName.replace("Middle Initial", middleInitial);

                    System.out.println();
                    System.out.println("PLEASE VERIFY YOUR FULL NAME: "
                            + fullName.toUpperCase());

                    break;
                }

                // 2. valueOf() METHOD
                case 2: {

                    System.out.println("===== valueOf() METHOD =====");

                    int num1;
                    int num2;

                    System.out.println("PLEASE ENTER TWO NUMBERS.");
                    System.out.println();

                    System.out.print("ENTER THE 1ST NUMBER: ");
                    num1 = scanner.nextInt();

                    System.out.print("ENTER THE 2ND NUMBER: ");
                    num2 = scanner.nextInt();
                    scanner.nextLine();

                    System.out.println();

                    System.out.println("OUTPUT NOT CONVERTED TO STRING: "
                            + (num1 + num2));

                    String convert = String.valueOf(num2);

                    System.out.println("OUTPUT CONVERTED TO STRING: "
                            + num1 + convert);

                    break;
                }

                // 3. contains() METHOD
                case 3: {

                    System.out.println("===== contains() METHOD =====");

                    String names = "{ Jhim, Rafael, Angel, Jirah, John, Michael, Jake }";

                    System.out.println("LIST OF NAMES: " + names);
                    System.out.println();

                    System.out.println("CHECK IF YOUR NAME IS ON THE LIST.");
                    System.out.println();

                    System.out.print("TYPE YOUR NAME: ");
                    String name = scanner.nextLine().toLowerCase().trim();

                    boolean isInTheList = names.toLowerCase().contains(name);

                    if (isInTheList) {
                        System.out.println("YOUR NAME IS ON THE LIST.");
                    } else {
                        System.out.println("NAME CAN'T BE FOUND.");
                    }

                    break;
                }

                // 4. endsWith() METHOD
                case 4: {

                    System.out.println("===== endsWith() METHOD =====");

                    String name1 = "Jhim Deiniel B. Manalo";
                    String name2 = "Angel B. Manalo";
                    String name3 = "John Rafael M. Lirio";
                    String name4 = "Cyrex Bendo";
                    String name5 = "Sean Bordarays";

                    int count = 0;

                    System.out.println("LIST OF NAMES:");
                    System.out.println("1. " + name1);
                    System.out.println("2. " + name2);
                    System.out.println("3. " + name3);
                    System.out.println("4. " + name4);
                    System.out.println("5. " + name5);

                    System.out.println();

                    System.out.print("ENTER A SURNAME TO SEARCH: ");
                    String surname = scanner.nextLine().trim();

                    if (name1.toLowerCase().endsWith(surname.toLowerCase())) {
                        count++;
                    }

                    if (name2.toLowerCase().endsWith(surname.toLowerCase())) {
                        count++;
                    }

                    if (name3.toLowerCase().endsWith(surname.toLowerCase())) {
                        count++;
                    }

                    if (name4.toLowerCase().endsWith(surname.toLowerCase())) {
                        count++;
                    }

                    if (name5.toLowerCase().endsWith(surname.toLowerCase())) {
                        count++;
                    }

                    System.out.println();
                    System.out.println("===== SEARCH RESULT =====");
                    System.out.println("SURNAME: " + surname);
                    System.out.println("TOTAL MATCHING NAMES: " + count);

                    break;
                }

                // 5. startsWith() METHOD
                case 5: {

                    System.out.println("===== startsWith() METHOD =====");

                    String name1 = "Jhim Deiniel B. Manalo";
                    String name2 = "Angel B. Manalo";
                    String name3 = "John Rafael M. Lirio";
                    String name4 = "Cyrex Bendo";
                    String name5 = "Sean Bordarays";

                    System.out.println("===== LIST OF NAMES =====");
                    System.out.println("1. " + name1);
                    System.out.println("2. " + name2);
                    System.out.println("3. " + name3);
                    System.out.println("4. " + name4);
                    System.out.println("5. " + name5);

                    System.out.print("\nENTER A NAME TO SEARCH: ");
                    String searchName = scanner.nextLine().trim();

                    System.out.println("\n===== SEARCH RESULT =====");

                    boolean found = false;

                    if (name1.toLowerCase().startsWith(searchName.toLowerCase())) {
                        System.out.println(name1);
                        found = true;
                    }

                    if (name2.toLowerCase().startsWith(searchName.toLowerCase())) {
                        System.out.println(name2);
                        found = true;
                    }

                    if (name3.toLowerCase().startsWith(searchName.toLowerCase())) {
                        System.out.println(name3);
                        found = true;
                    }

                    if (name4.toLowerCase().startsWith(searchName.toLowerCase())) {
                        System.out.println(name4);
                        found = true;
                    }

                    if (name5.toLowerCase().startsWith(searchName.toLowerCase())) {
                        System.out.println(name5);
                        found = true;
                    }

                    if (!found) {
                        System.out.println("NO MATCHING NAME FOUND.");
                    }

                    break;
                }

                // 6. indexOf() METHOD
                case 6: {

                    System.out.println("===== indexOf() METHOD =====");

                    String fullName = "Jhim Deiniel B. Manalo";

                    System.out.println("FULL NAME: " + fullName);

                    System.out.print("\nENTER A WORD OR LETTER TO SEARCH: ");
                    String search = scanner.nextLine();

                    int index = fullName.toLowerCase().indexOf(search.toLowerCase());

                    if (index != -1) {

                        System.out.println("\n===== SEARCH RESULT =====");
                        System.out.println("FOUND: " + search);
                        System.out.println("INDEX POSITION: " + index);

                    } else {

                        System.out.println("\nNO MATCHING TEXT FOUND.");

                    }

                    break;
                }

                // 7. toCharArray() METHOD
                case 7: {

                    System.out.println("===== toCharArray() METHOD =====");

                    System.out.print("ENTER YOUR NICK NAME: ");
                    String fullName = scanner.nextLine();

                    char[] characters = fullName.toCharArray();

                    System.out.println("\n===== CHARACTER BREAKDOWN =====");

                    for (int i = 0; i < characters.length; i++) {

                        System.out.println("INDEX " + i + " : " + characters[i]);

                    }

                    System.out.println();
                    System.out.println("TOTAL CHARACTERS: " + characters.length);

                    break;
                }

                // EXIT PROGRAM
                case 0: {

                    System.out.println("THANK YOU FOR USING JAVA STRING METHODS!");
                    break;

                }

                // INVALID INPUT
                default: {

                    System.out.println("INVALID SELECTION! PLEASE TRY AGAIN.");
                    break;

                }

            }

            // RETURN TO MENU
            if (choice != 0) {
                System.out.println("\nReturning to Main Menu...");
            }

        } while (choice != 0);

        scanner.close();

    }
}
