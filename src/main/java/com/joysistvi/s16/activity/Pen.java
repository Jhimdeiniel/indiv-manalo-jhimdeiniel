
package com.joysistvi.s16.activity;

public abstract class Pen {

    private String brand;
    private String color;
    private double weightInGrams;

    // Constructor
    public Pen(String brand, String color, double weightInGrams) {
        this.brand = brand;
        this.color = color;
        this.weightInGrams = weightInGrams;
    }

    // Getters
    public String getBrand() {
        return brand;
    }

    public String getColor() {
        return color;
    }

    public double getWeightInGrams() {
        return weightInGrams;
    }

    // Setters
    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setWeightInGrams(double weightInGrams) {
        this.weightInGrams = weightInGrams;
    }

    // Abstract method
    public abstract void write();

    // Overloaded write method 1
    public void write(String text) {
        System.out.println("Writing \"" + text + "\" with a pen.");
    }

    // Overloaded write method 2
    public void write(String text, String inkColor) {
        System.out.println("Writing \"" + text + "\" in "
                + inkColor + " ink with a pen.");
    }

    // Method to prepare the pen
    public void prepareToWrite() {
        System.out.println("Preparing the pen to write.");
    }

    // Regular method
    public void store() {
        System.out.println("Storing the pen in the pencil case.");
    }

    // toString()
    @Override
    public String toString() {
        return "Brand: " + brand
                + "\nColor: " + color
                + "\nWeight in Grams: " + weightInGrams;
    }
}
