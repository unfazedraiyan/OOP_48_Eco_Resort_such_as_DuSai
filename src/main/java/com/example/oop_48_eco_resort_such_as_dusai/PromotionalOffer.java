package com.example.oop_48_eco_resort_such_as_dusai;

public class PromotionalOffer {

    private String offerName;
    private double discountPercentage;
    private String applicableService;
    private String startDate;
    private String endDate;

    public PromotionalOffer(String offerName, double discountPercentage,
                            String applicableService, String startDate,
                            String endDate) {

        this.offerName = offerName;
        this.discountPercentage = discountPercentage;
        this.applicableService = applicableService;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public void createOffer() {
        if (offerName.isEmpty() || discountPercentage <= 0
                || discountPercentage > 100) {
            System.out.println("Invalid promotional offer!");
        } else {
            System.out.println("Promotional Offer Created Successfully.");
        }
    }

    public void displayOffer() {
        System.out.println("Offer Name: " + offerName);
        System.out.println("Discount: " + discountPercentage + "%");
        System.out.println("Applicable Service: " + applicableService);
        System.out.println("Start Date: " + startDate);
        System.out.println("End Date: " + endDate);
        System.out.println("==============================");
    }
}