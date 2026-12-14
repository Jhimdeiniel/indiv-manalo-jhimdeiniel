
package com.joysistvi.s16.activity;

public class Marker extends Pen implements Refillable {

    private boolean permanent;

    // Constructor
    public Marker(String brand, String color, double weightInGrams,
                  boolean permanent) {

        super(brand, color, weightInGrams);
        this.permanent = permanent;
    }

    // Getter
    public boolean isPermanent() {
        return permanent;
    }

    // Setter
    public void setPermanent(boolean permanent) {
        this.permanent = permanent;
    }

    // Implement abstract write()
    @Override
    public void write() {
        System.out.println("Writing boldly with a marker.");
    }

    // Implement refill()
    @Override
    public void refill() {
        System.out.println("Refilling the marker ink.");
    }

    // Implement prepareToWrite()
    @Override
    public void prepareToWrite() {
        System.out.println("Removing the marker cap.");
    }

    // toString()
    @Override
    public String toString() {
        return "Type: Marker\n"
                + super.toString()
                + "\nPermanent: " + (permanent ? "Yes" : "No");
    }
}
