
package com.joysistvi.s11.activity;

import java.util.Scanner;

public class MathMethods_Activity {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int choice;

        do {

            System.out.println("\n======================================");
            System.out.println("       JAVA MATH METHODS MENU");
            System.out.println("======================================");
            System.out.println("[1] Math.abs()     - Budget Difference");
            System.out.println("[2] Math.max()     - Highest Exam Grade");
            System.out.println("[3] Math.min()     - Cheapest Product");
            System.out.println("[4] Math.pow()     - Square Area");
            System.out.println("[5] Math.sqrt()    - Square Root");
            System.out.println("[6] Math.round()   - Final Grade");
            System.out.println("[7] Math.ceil()    - Delivery Vehicles");
            System.out.println("[8] Math.floor()   - Products to Buy");
            System.out.println("[9] Math.random()  - Random Number");
            System.out.println("[10] Math.exp()    - Savings Growth");
            System.out.println("[0] Exit");
            System.out.println("======================================");

            System.out.print("Choose a Math Method: ");
            choice = scanner.nextInt();

            System.out.println();

            switch (choice) {

                case 1:

                    // Kinukuha ang diperensya ng budget at nagastos.
                    System.out.println("=== BUDGET DIFFERENCE ===");

                    System.out.print("Enter your budget: ");
                    double budget = scanner.nextDouble();

                    System.out.print("Enter your expenses: ");
                    double expenses = scanner.nextDouble();

                    double difference = Math.abs(budget - expenses);

                    System.out.println("--------------------------------------");
                    System.out.println("Budget Difference: PHP " + difference);

                    break;


                case 2:

                    // Hinahanap kung alin sa dalawang exam scores ang mas mataas.
                    System.out.println("=== HIGHEST EXAM GRADE ===");

                    System.out.print("Enter first exam score: ");
                    double exam1 = scanner.nextDouble();

                    System.out.print("Enter second exam score: ");
                    double exam2 = scanner.nextDouble();

                    double highest = Math.max(exam1, exam2);

                    System.out.println("--------------------------------------");
                    System.out.println("Highest Grade: " + highest);

                    break;


                case 3:

                    // Hinahanap kung alin sa dalawang produkto ang mas mura.
                    System.out.println("=== CHEAPEST PRODUCT ===");

                    System.out.print("Enter price of Store 1: ");
                    double store1 = scanner.nextDouble();

                    System.out.print("Enter price of Store 2: ");
                    double store2 = scanner.nextDouble();

                    double cheapest = Math.min(store1, store2);

                    System.out.println("--------------------------------------");
                    System.out.println("Cheapest Price: PHP " + cheapest);

                    break;


                case 4:

                    // Kinukuha ang area ng square gamit ang side x side.
                    //
                    System.out.println("=== SQUARE AREA ===");

                    System.out.print("Enter the side of the garden (meters): ");
                    double side = scanner.nextDouble();

                    double area = Math.pow(side, 2);

                    System.out.println("--------------------------------------");
                    System.out.println("Garden Area: " + area + " square meters");

                    break;


                case 5:

                    // Kinukuha ang haba ng side gamit ang square root ng area.
                    System.out.println("=== SQUARE ROOT ===");

                    System.out.print("Enter the area of the lot: ");
                    double lotArea = scanner.nextDouble();

                    double lotSide = Math.sqrt(lotArea);

                    System.out.println("--------------------------------------");
                    System.out.println("Length of Each Side: " + lotSide + " meters");

                    break;


                case 6:

                    // Niroround ang average grade sa pinakamalapit na whole number.
                    System.out.println("=== FINAL GRADE ===");

                    System.out.print("Enter your average grade: ");
                    double average = scanner.nextDouble();

                    long finalGrade = Math.round(average);

                    System.out.println("--------------------------------------");
                    System.out.println("Final Grade: " + finalGrade);

                    break;


                case 7:

                    // Kinukuha kung ilang delivery vehicles ang kailangan.
                    System.out.println("=== DELIVERY VEHICLES ===");

                    System.out.print("Enter total number of packages: ");
                    double packages = scanner.nextDouble();

                    System.out.print("Enter vehicle capacity: ");
                    double capacity = scanner.nextDouble();

                    if (packages >= 0 && capacity > 0) {

                        int vehicles = (int) Math.ceil(packages / capacity);

                        System.out.println("--------------------------------------");
                        System.out.println("Vehicles Needed: " + vehicles);

                    } else {

                        System.out.println("Invalid input! Enter valid numbers.");

                    }

                    break;


                case 8:

                    // Kinukuha kung ilang buong produkto ang mabibili sa budget.
                    System.out.println("=== PRODUCTS TO BUY ===");

                    System.out.print("Enter your budget: ");
                    double shoppingBudget = scanner.nextDouble();

                    System.out.print("Enter price per product: ");
                    double productPrice = scanner.nextDouble();

                    if (shoppingBudget >= 0 && productPrice > 0) {

                        int quantity = (int) Math.floor(shoppingBudget / productPrice);

                        System.out.println("--------------------------------------");
                        System.out.println("Products You Can Buy: " + quantity);

                    } else {

                        System.out.println("Invalid input! Enter valid numbers.");

                    }

                    break;


                case 9:

                    // Gumagawa ng random whole number sa pagitan ng minimum at maximum.
                    System.out.println("=== RANDOM NUMBER GENERATOR ===");

                    System.out.print("Enter minimum number: ");
                    int minimum = scanner.nextInt();

                    System.out.print("Enter maximum number: ");
                    int maximum = scanner.nextInt();

                    if (minimum <= maximum) {

                        int winner = (int) (Math.random() * (maximum - minimum + 1)) + minimum;

                        System.out.println("--------------------------------------");
                        System.out.println("Random Number: " + winner);

                    } else {

                        System.out.println("Invalid input! Minimum must not exceed maximum.");

                    }

                    break;


                case 10:

                    // Kinukuha ang projected savings gamit ang exponential growth formula.
                    System.out.println("=== SAVINGS GROWTH ===");

                    System.out.print("Enter initial savings: ");
                    double savings = scanner.nextDouble();

                    System.out.print("Enter annual growth rate (%): ");
                    double rate = scanner.nextDouble();

                    System.out.print("Enter number of years: ");
                    double years = scanner.nextDouble();

                    double futureValue = savings * Math.exp((rate / 100) * years);

                    System.out.println("--------------------------------------");
                    System.out.println("Projected Savings: PHP " + futureValue);

                    break;


                case 0:

                    // Tinatapos ang program kapag pinili ang zero.
                    System.out.println("======================================");
                    System.out.println("Thank you for using Math Methods!");
                    System.out.println("Program Terminated.");
                    System.out.println("======================================");

                    break;


                default:

                    // Ipinapakita ito kapag walang katumbas na option ang pinili.
                    System.out.println("Invalid choice! Please select from 0 to 10.");

                    break;

            }

        } while (choice != 0);

        // Isinasara ang Scanner pagkatapos lumabas sa program.
        scanner.close();

    }
}
