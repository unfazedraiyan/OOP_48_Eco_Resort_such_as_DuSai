package com.example.oop_48_eco_resort_such_as_dusai;

public class CampaignPerformance {

    private String campaignName;
    private String startDate;
    private String endDate;
    private int numberOfBookings;

    public CampaignPerformance(String campaignName, String startDate,
                               String endDate, int numberOfBookings) {

        this.campaignName = campaignName;
        this.startDate = startDate;
        this.endDate = endDate;
        this.numberOfBookings = numberOfBookings;
    }

    public void viewData() {
        System.out.println("Campaign Data Loaded Successfully.");
    }

    public void calculateResult() {
        System.out.println("Campaign: " + campaignName);
        System.out.println("Date Range: " + startDate + " to " + endDate);
        System.out.println("Total Bookings: " + numberOfBookings);

        if (numberOfBookings > 0) {
            System.out.println("Campaign Performance: Successful");
        } else {
            System.out.println("Campaign Performance: No Bookings");
        }
    }

    public void displayReport() {
        calculateResult();
        System.out.println("Campaign Performance Report Generated.");
        System.out.println("==============================");
    }
}