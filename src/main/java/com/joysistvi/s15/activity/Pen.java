
package com.joysistvi.s15.activity;

public class Pen {

    private String brand;
    private String color;
    private double weight;

    // Constructor
    public Pen(String brand, String color, double weight) {
        this.brand = brand;
        this.color = color;
        this.weight = weight;
    }

    // Getters
    public String getBrand() {
        return brand;
    }

    public String getColor() {
        return color;
    }

    public double getWeight() {
        return weight;
    }

    // Default write method
    public void write() {
        System.out.println("Writing with a pen.");
    }

    // Default refill method
    public void refill() {
        System.out.println("Refilling the pen.");
    }

    // Default prepare method
    public void prepareToWrite() {
        System.out.println("Preparing the pen to write.");
    }

    // Method overloading: One parameter
    public void write(String text) {
        System.out.println("Writing \"" + text + "\" with a pen.");
    }

    // Method overloading: Two parameters
    public void write(String text, String inkColor) {
        System.out.println("Writing \"" + text + "\" in " + inkColor + " ink with a pen.");
    }

    @Override
    public String toString() {
        return "Brand: " + brand +
                "\nColor: " + color +
                "\nWeight in Grams: " + weight;
    }
}
