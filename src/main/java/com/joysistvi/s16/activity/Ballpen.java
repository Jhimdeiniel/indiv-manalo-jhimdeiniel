
package com.joysistvi.s16.activity;

public class Ballpen extends Pen implements Refillable, Clickable {

    private double pointSize;

    // Constructor
    public Ballpen(String brand, String color, double weightInGrams,
                   double pointSize) {

        super(brand, color, weightInGrams);
        this.pointSize = pointSize;
    }

    // Getter
    public double getPointSize() {
        return pointSize;
    }

    // Setter
    public void setPointSize(double pointSize) {
        this.pointSize = pointSize;
    }

    // Implement abstract write()
    @Override
    public void write() {
        System.out.println("Writing smoothly with a ballpen.");
    }

    // Implement refill()
    @Override
    public void refill() {
        System.out.println("Replacing the ballpen ink refill.");
    }

    // Implement prepareToWrite()
    @Override
    public void prepareToWrite() {
        System.out.println("Clicking the ballpen to extend the tip.");
    }

    // Implement click()
    @Override
    public void click() {
        System.out.println(CLICK_SOUND + " The ballpen tip comes out.");
    }

    // toString()
    @Override
    public String toString() {
        return "Type: Ballpen\n"
                + super.toString()
                + "\nPoint Size: " + pointSize;
    }
}
