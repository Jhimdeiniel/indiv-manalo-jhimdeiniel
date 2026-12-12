package com.joysistvi.s13.discussion;

public class Ballpen {

    private String brand;
    private String color;
    private double weightInGrams;
    private double pointSize;



    // Default constructor
    public Ballpen(String brand, String color, double weightInGrams, double pointSize){

        this.brand = brand;
        this.color = color;
        this.pointSize = pointSize;
        this.weightInGrams = weightInGrams;
    }







    public void setBrand(String brand){
        this.brand = brand;
    }

    public void setColor(String color){
        this.color = color;
    }

    public void setWeightInGrams(double weightInGrams){
        this.weightInGrams = weightInGrams;
    }

    public void setPointSize(double pointSize){
        this.pointSize = pointSize;
    }

    public String getBrand(){
        return brand;
    }

    public String getColor(){
        return color;
    }

    public double getWeightInGrams(){
        return weightInGrams;
    }

    public double getPointSize(){
        return pointSize;
    }

    @Override
    public String toString(){
        return "Brand: " + brand + "\n"
                + "Color: " + color + "\n"
                + "Point Size: " + pointSize + "\n"
                + "Weight : " + weightInGrams;
    }
}
