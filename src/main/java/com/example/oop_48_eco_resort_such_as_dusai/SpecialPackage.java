package com.example.oop_48_eco_resort_such_as_dusai;

public class SpecialPackage {

    private String packageName;
    private String description;
    private String roomType;
    private String additionalServices;
    private double packagePrice;
    private String validityPeriod;

    public SpecialPackage(String packageName, String description,
                          String roomType, String additionalServices,
                          double packagePrice, String validityPeriod) {

        this.packageName = packageName;
        this.description = description;
        this.roomType = roomType;
        this.additionalServices = additionalServices;
        this.packagePrice = packagePrice;
        this.validityPeriod = validityPeriod;
    }

    public void savePackage() {
        if (packageName.isEmpty() || packagePrice <= 0) {
            System.out.println("Invalid Package Information!");
        } else {
            System.out.println("Special Package Created Successfully.");
        }
    }

    public void displayPackage() {
        System.out.println("Package Name: " + packageName);
        System.out.println("Description: " + description);
        System.out.println("Room Type: " + roomType);
        System.out.println("Additional Services: " + additionalServices);
        System.out.println("Package Price: " + packagePrice);
        System.out.println("Validity Period: " + validityPeriod);
        System.out.println("==============================");
    }
}