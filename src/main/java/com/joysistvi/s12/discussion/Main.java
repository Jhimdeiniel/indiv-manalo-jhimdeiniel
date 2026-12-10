package com.joysistvi.s12.discussion;

public class Main {

    public static void main(String[] args) {
        //Instantiating an object
        Laptop laptop = new Laptop();

        laptop.brand = "ASUS";
        laptop.color = "Black";
        laptop.cpu = "Ryzen 55600g";
        laptop.ramInGb = 16;
        laptop.weightInKg = 1.2f;

        laptop.browse();
        laptop.watchMovie();

        Laptop laptop1 = new Laptop();
        laptop1.brand = "Hp";
        laptop1.color = "Red";
        laptop1.cpu = "Ryzen 7g";
        laptop1.ramInGb = 16;
        laptop1.weightInKg = 1.3f;

        laptop1.storeFiles();
        laptop1.playGames();
        laptop1.editVid();

        Laptop laptop2 = new Laptop();
        laptop2.brand = "ROG";
        laptop2.color = "Red";
        laptop2.cpu = "Ryzen 7 55600";
        laptop2.ramInGb = 16;
        laptop2.weightInKg = 1.2f;

        laptop2.browse();
        laptop2.playGames();
    }
}
