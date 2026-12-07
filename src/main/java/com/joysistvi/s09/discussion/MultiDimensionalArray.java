
package com.joysistvi.s09.discussion;

import java.util.Scanner;

public class MultiDimensionalArray {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        /*int[][] numbers = {
                {1, 2, 3, 4, 5},
                {6, 7, 8, 9, 10},
                {2, 4, 6, 8, 10}
        };

        String[][] planets = {
                {"Mercury", "Earth", "Venus", "Mars"},
                {"Jupiter", "Saturn", "Uranus", "Neptune"}
        };*/

        /*
        System.out.println(numbers[0][4]);
        System.out.println(planets[0][3]);

        System.out.println(planets.length);
        System.out.println(numbers[1].length);
        */

        /*planets[0][0] = scanner.nextLine();
        planets[0][1] = "Earth";
        planets[0][2] = "Venus";
        */
        String[][] planets = new String[2][4];

        // Traversing a multi-dimensional array using nested loop
        for (int row = 0; row < planets.length; row++) {
            for (int column = 0; column < planets[row].length; column++) {
                System.out.print("Enter Planet[" + row + "]" + "[" + column + "]: ");
                planets[row][column] = scanner.nextLine();

            }
            System.out.println();
        }



        System.out.println("\nTraversing a multi-dimensional array using for-each loop");

        for (String[] row : planets) {
            for (String column : row) {
                System.out.println(column);
            }
            System.out.println();
        }
    }
}
