
package com.joysistvi.s16.activity;

public class Main {

    // Accepts any object that extends Pen
    public static void testPen(Pen pen) {

        System.out.println(pen);
        pen.write();
        pen.prepareToWrite();
        pen.store();
    }

    // Accepts any object that implements Refillable
    public static void testRefillable(Refillable refillable) {

        refillable.refill();

        System.out.println("Maximum refills: "
                + Refillable.MAX_REFILLS);
    }

    // Accepts only objects that implement Clickable
    public static void testClickable(Clickable clickable) {

        clickable.click();
    }

    public static void main(String[] args) {


        Ballpen ballpen = new Ballpen(
                "Pilot", "Black", 20.0, 1.0);

        Marker marker = new Marker(
                "Pentel", "Red", 35.0, true);

        Pencil pencil = new Pencil(
                "Mongol", "Yellow", 10.0, "2B");


        // TEST PEN

        System.out.println("\n=== testPen(): Ballpen ===");
        testPen(ballpen);

        System.out.println("\n=== testPen(): Marker ===");
        testPen(marker);

        System.out.println("\n=== testPen(): Pencil ===");
        testPen(pencil);



        // TEST REFILLABLE

        System.out.println("\n=== testRefillable() ===");

        testRefillable(ballpen);
        testRefillable(marker);
        testRefillable(pencil);


        // TEST CLICKABLE

        System.out.println("\n=== testClickable() ===");

        testClickable(ballpen);



        // METHOD OVERLOADING

        System.out.println("\n=== Overloaded write() methods ===");

        Pen writingDemo = new Ballpen(
                "Pilot", "Black", 20.0, 1.0);

        writingDemo.write("Hello");
        writingDemo.write("Hello", "Blue");
    }
}
