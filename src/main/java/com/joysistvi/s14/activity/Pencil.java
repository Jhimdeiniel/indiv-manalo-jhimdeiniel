
package com.joysistvi.s14.activity;

public class Pencil extends Pen {

    // Additional data member
    private String hardness;

    // Parameterized constructor
    public Pencil(String brand, String color, double weightInGrams, String hardness) {
        super(brand, color, weightInGrams);
        this.hardness = hardness;
    }

    // Getter and Setter
    public String getHardness() {
        return hardness;
    }

    public void setHardness(String hardness) {
        this.hardness = hardness;
    }

    // Override write()
    @Override
    public void write() {
        System.out.println("Writing with a pencil.");
    }

    // Override toString()
    @Override
    public String toString() {
        return "Type: Pencil\n" +
                super.toString() +
                "\nHardness: " + hardness;
    }
}
