
package com.joysistvi.s16.activity;

public class Pencil extends Pen implements Refillable {

    private String hardness;

    // Constructor
    public Pencil(String brand, String color, double weightInGrams,
                  String hardness) {

        super(brand, color, weightInGrams);
        this.hardness = hardness;
    }

    // Getter
    public String getHardness() {
        return hardness;
    }

    // Setter
    public void setHardness(String hardness) {
        this.hardness = hardness;
    }

    // Implement abstract write()
    @Override
    public void write() {
        System.out.println("Writing with a pencil.");
    }

    // Implement refill()
    @Override
    public void refill() {
        System.out.println("Replacing the pencil lead.");
    }

    // Implement prepareToWrite()
    @Override
    public void prepareToWrite() {
        System.out.println("Sharpening the pencil.");
    }

    // toString()
    @Override
    public String toString() {
        return "Type: Pencil\n"
                + super.toString()
                + "\nHardness: " + hardness;
    }
}
