package com.pluralsight;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        // Create the ArrayList to hold all assets
        ArrayList<Asset> myAssets = new ArrayList<>();

        // Add at least 2 houses
        myAssets.add(new House(
                "My House",
                "2017-09-01",
                320000.00,
                "123 Main Blvd, California",
                1,       // excellent condition
                2000,    // square feet
                8000     // lot size in square feet
        ));

        myAssets.add(new House(
                "My Vacation Beach Home",
                "2030-01-10",
                210000.00,
                "123 Beach St, California",
                2,       // good condition
                1500,    // square feet
                5000     // lot size in square feet
        ));

        // Add at least 2 vehicles
        myAssets.add(new Vehicle(
                "My Car",
                "2025-09-10",
                35000.00,
                "Honda Civic",
                2023,    // year
                45000    // odometer
        ));

        myAssets.add(new Vehicle(
                "Work Car",
                "2026-09-20",
                28000.00,
                "Toyota Highlander",
                2013,    // year
                130000   // odometer - over 100k miles
        ));

        // Loop through all assets and display their details
        System.out.println("=== Asset Manager ===");
        System.out.println();

        for (int i = 0; i < myAssets.size(); i++) {
            Asset asset = myAssets.get(i);

            // Use instanceof to detect the type of asset
            String typeMessage = "";

            if (myAssets.get(i) instanceof House) {
                House house = (House) myAssets.get(i);
                typeMessage = "House at " + house.getAddress()
                        + " | Condition: " + house.getConditionLabel()
                        + " | " + house.getSquareFoot() + " sq ft";

            } else if (myAssets.get(i) instanceof Vehicle) {
                Vehicle vehicle = (Vehicle) myAssets.get(i);
                typeMessage = "Vehicle: " + vehicle.getYear()
                        + " " + vehicle.getMakeModel()
                        + " | Odometer: " + vehicle.getOdometer() + " miles";
            }

            // Display all asset information
            System.out.println("Description:    " + asset.getDescription());
            System.out.println("Date Acquired:  " + asset.getDateAcquired());
            System.out.printf( "Original Cost:  $%,.2f%n", asset.getOriginalCost());
            System.out.printf( "Current Value:  $%,.2f%n", asset.getValue());
            System.out.println("Details:        " + typeMessage);
            System.out.println();
        }

        // Display total value of all assets
        double totalValue = 0;

        for (Asset asset : myAssets) {
            totalValue += asset.getValue();
        }

        System.out.printf("Total Portfolio Value: $%,.2f%n", totalValue);
    }
}

