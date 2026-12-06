
package com.joysistvi.s06.activity;

import java.util.Scanner;

public class LoadRegistrationSimulator {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String ussdCode;
        int firstChoice, secondChoice, thirdChoice;

        String mainPromos = "";
        String subPromos = "";
        String details = "";

        // USSD Verification
        System.out.println("====================================");
        System.out.println("        Welcome ka TNT!");
        System.out.println("====================================");
        System.out.println("Please Dial *123# to see new Promos!\n");

        while (true) {
            System.out.print("Enter USSD: ");
            ussdCode = scanner.nextLine();

            if (ussdCode.equals("*123#")) {
                break;
            } else {
                System.out.println("-------------------------------------");
                System.out.println("Invalid USSD code! Please try again...");
                System.out.println("-------------------------------------\n");
            }
        }

        // Main Menu
        System.out.println("\n====================================");
        System.out.println("        Choose na ka TNT!");
        System.out.println("====================================");
        System.out.println("\t[1] SurfSaya");
        System.out.println("\t[2] SayaAll");
        System.out.println("\t[3] All Data/All Access");
        System.out.println("\t[4] Magic Data");
        System.out.println("\t[5] Unli 5G with Non-Stop Data(NSD)");
        System.out.println("====================================");
        System.out.print("Enter a choice: ");
        firstChoice = scanner.nextInt();
        System.out.println("\n====================================");


        // Promo Categories
        switch (firstChoice) {

            case 1:
                mainPromos = "SurfSaya";
                System.out.println("====================================");
                System.out.println("\tSurfSaya Promos ");
                System.out.println("====================================");
                System.out.println("\t[1] SurfSaya 20");
                System.out.println("\t[2] SurfSaya 30");
                System.out.println("\t[3] SurfSaya 49");
                System.out.println("\t[4] SurfSaya 99");
                System.out.println("\t[5] SurfSaya 199");
                System.out.println("====================================");
                System.out.print("Enter a choice: ");
                secondChoice = scanner.nextInt();
                System.out.println("====================================");


                switch (secondChoice) {
                    case 1:
                        subPromos = "SurfSaya 20";
                        details = "300MB open-access + 150MB/day app data, unli all-net calls & texts (2 days)";
                        break;
                    case 2:
                        subPromos = "SurfSaya 30";
                        details = "450MB open-access + 250MB/day app data, unli all-net calls & texts (3 days)";
                        break;
                    case 3:
                        subPromos = "SurfSaya 49";
                        details = "500MB open-access + 100MB/day app data, unli all-net calls & texts (7 days)";
                        break;
                    case 4:
                        subPromos = "SurfSaya 99";
                        details = "1.5GB open-access + 100MB/day app data, unli all-net calls & texts (7 days)";
                        break;
                    case 5:
                        subPromos = "SurfSaya 199";
                        details = "2GB open-access + 200MB/day app data, unli all-net calls & texts (30 days)";
                        break;
                    default:
                        System.out.println("Invalid Promo Choice!");
                }
                break;

            case 2:
                mainPromos = "SayaAll";

                System.out.println("====================================");
                System.out.println("*** SayaAll Promos ***");
                System.out.println("====================================");
                System.out.println("\t[1] Saya All 50");
                System.out.println("\t[2] Saya All 99");
                System.out.println("\t[3] Saya All 109");
                System.out.println("\t[4] Saya All 149");
                System.out.println("\t[5] Saya All 449");
                System.out.println("====================================");
                System.out.print("Enter a choice: ");
                secondChoice = scanner.nextInt();
                System.out.println("====================================");


                switch (secondChoice) {
                    case 1:
                        subPromos = "Saya All 50";
                        details = "3GB open-access + 3GB each for FB & TikTok, unli calls & texts (3 days)";
                        break;
                    case 2:
                        subPromos = "Saya All 99";
                        details = "7GB open-access + 3GB 5G + 10GB app data, unli calls & texts (7 days)";
                        break;
                    case 3:
                        subPromos = "Saya All 109";
                        details = "7GB open-access + 3GB 5G + unli FB/TikTok/ML, unli calls & texts (7 days)";
                        break;
                    case 4:
                        subPromos = "Saya All 149";
                        details = "12GB open-access + 7GB 5G + unli FB/TikTok/ML, unli calls & texts (7 days)";
                        break;
                    case 5:
                        subPromos = "Saya All 449";
                        details = "20GB open-access + 15GB 5G + unli FB/TikTok/ML, unli calls & texts (28 days)";
                        break;
                    default:
                        System.out.println("Invalid Promo Choice!");
                }
                break;

            case 3:
                mainPromos = "All Data / All Access";

                System.out.println("====================================");
                System.out.println("*** All Data / All Access Promos ***");
                System.out.println("====================================");
                System.out.println("\t[1] All Data 50");
                System.out.println("\t[2] All Data 99");
                System.out.println("\t[3] All Access 99");
                System.out.println("\t[4] All Data 299");
                System.out.println("\t[5] All Data 599");
                System.out.println("====================================");
                System.out.print("Enter a choice: ");
                secondChoice = scanner.nextInt();
                System.out.println("====================================");


                switch (secondChoice) {
                    case 1:
                        subPromos = "All Data 50";
                        details = "2GB shareable data for all sites and apps (3 days)";
                        break;
                    case 2:
                        subPromos = "All Data 99";
                        details = "6GB shareable data for all sites and apps (7 days)";
                        break;
                    case 3:
                        subPromos = "All Access 99";
                        details = "5GB open-access data + unli all-net calls & texts (15 days)";
                        break;
                    case 4:
                        subPromos = "All Data 299";
                        details = "24GB shareable data for all sites and apps (30 days)";
                        break;
                    case 5:
                        subPromos = "All Data 599";
                        details = "48GB shareable data for all sites and apps (60 days)";
                        break;
                    default:
                        System.out.println("Invalid Promo Choice!");
                }
                break;

            case 4:
                mainPromos = "Magic Data";

                System.out.println("====================================");
                System.out.println("*** Magic Data Promos ***");
                System.out.println("====================================");
                System.out.println("\t[1] Magic Data 99");
                System.out.println("\t[2] Magic Data 149");
                System.out.println("\t[3] Magic Data 249");
                System.out.println("\t[4] Magic Data 349");
                System.out.println("\t[5] Magic Data 549");
                System.out.println("====================================");
                System.out.print("Enter a choice: ");
                secondChoice = scanner.nextInt();
                System.out.println("====================================");


                switch (secondChoice) {
                    case 1:
                        subPromos = "Magic Data 99";
                        details = "2GB open-access data for all sites and apps (No expiry)";
                        break;
                    case 2:
                        subPromos = "Magic Data 149";
                        details = "3GB open-access data for all sites and apps (No expiry)";
                        break;
                    case 3:
                        subPromos = "Magic Data 249";
                        details = "Open-access data bundle for all sites and apps (No expiry)";
                        break;
                    case 4:
                        subPromos = "Magic Data 349";
                        details = "16GB open-access data for all sites and apps (No expiry)";
                        break;
                    case 5:
                        subPromos = "Magic Data 549";
                        details = "38GB open-access data for all sites and apps (No expiry)";
                        break;
                    default:
                        System.out.println("Invalid Promo Choice!");
                }
                break;

            case 5:
                mainPromos = "Unli 5G with NSD";

                System.out.println("====================================");
                System.out.println("*** Unli 5G with NSD Promos ***");
                System.out.println("====================================");
                System.out.println("\t[1] Unli 5G w/ NSD 35");
                System.out.println("\t[2] Unli 5G w/ NSD 90");
                System.out.println("\t[3] Unli 5G w/ NSD 195");
                System.out.println("\t[4] Unli 5G w/ NSD 399");
                System.out.println("\t[5] Unli 5G w/ NSD 749");
                System.out.println("====================================");
                System.out.print("Enter a choice: ");
                secondChoice = scanner.nextInt();
                System.out.println("====================================");


                switch (secondChoice) {
                    case 1:
                        subPromos = "Unli 5G w/ NSD 35";
                        details = "Unlimited 5G + Non-Stop 4G data (1 day)";
                        break;
                    case 2:
                        subPromos = "Unli 5G w/ NSD 90";
                        details = "Unlimited 5G + Non-Stop 4G data (3 days)";
                        break;
                    case 3:
                        subPromos = "Unli 5G w/ NSD 195";
                        details = "Unlimited 5G + Non-Stop 4G data (7 days)";
                        break;
                    case 4:
                        subPromos = "Unli 5G w/ NSD 399";
                        details = "Unlimited 5G + Non-Stop 4G data (15 days)";
                        break;
                    case 5:
                        subPromos = "Unli 5G w/ NSD 749";
                        details = "Unlimited 5G + Non-Stop 4G data (28 days)";
                        break;
                    default:
                        System.out.println("Invalid Promo Choice!");
                }
                break;

            default:
                System.out.println("Invalid Category Choice!");
        }


        if (!subPromos.equals("")) {

            System.out.println("\n====================================");
            System.out.println("\t " + subPromos + " Promo ");
            System.out.println("====================================");
            System.out.println("-> " + details);
            System.out.println("\t[1] Subscribe");
            System.out.println("\t[2] Exit");
            System.out.println("====================================");
            System.out.print("Enter a choice: ");
            thirdChoice = scanner.nextInt();
            System.out.println("====================================");



            if (thirdChoice == 1) {
                System.out.println("\nYou are now subscribed to " + subPromos);
                System.out.println("Thank You!");
            } else if (thirdChoice == 2) {
                System.out.println("\n====================================");
                System.out.println("Thank you for using TNT Services!");
                System.out.println("====================================");
            } else {
                System.out.println("\nInvalid Choice!");
            }
        }

        scanner.close();
    }
}
