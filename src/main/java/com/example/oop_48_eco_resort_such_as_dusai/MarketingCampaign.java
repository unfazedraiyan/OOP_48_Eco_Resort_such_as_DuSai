package com.example.oop_48_eco_resort_such_as_dusai;

public class MarketingCampaign {

    private String campaignName;
    private String description;
    private String services;
    private String startDate;
    private String endDate;

    public MarketingCampaign(String campaignName, String description,
                             String services, String startDate,
                             String endDate) {

        this.campaignName = campaignName;
        this.description = description;
        this.services = services;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public void saveCampaign() {
        if (campaignName.isEmpty()) {
            System.out.println("Campaign name is required!");
        } else {
            System.out.println("Campaign Saved Successfully.");
        }
    }

    public void displayCampaign() {
        System.out.println("Campaign Name: " + campaignName);
        System.out.println("Description: " + description);
        System.out.println("Services: " + services);
        System.out.println("Start Date: " + startDate);
        System.out.println("End Date: " + endDate);
        System.out.println("==============================");
    }
}