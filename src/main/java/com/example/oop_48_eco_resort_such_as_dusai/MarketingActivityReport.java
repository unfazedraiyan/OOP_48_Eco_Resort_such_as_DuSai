package com.example.oop_48_eco_resort_such_as_dusai;

public class MarketingActivityReport {

    private String reportPeriod;
    private int totalCampaigns;
    private int totalOffers;
    private int totalAdvertisements;
    private int totalSocialMediaPosts;

    public MarketingActivityReport(String reportPeriod, int totalCampaigns,
                                   int totalOffers, int totalAdvertisements,
                                   int totalSocialMediaPosts) {

        this.reportPeriod = reportPeriod;
        this.totalCampaigns = totalCampaigns;
        this.totalOffers = totalOffers;
        this.totalAdvertisements = totalAdvertisements;
        this.totalSocialMediaPosts = totalSocialMediaPosts;
    }

    public void loadCampaigns() {
        System.out.println("Campaign Records Loaded Successfully.");
    }

    public void loadOffers() {
        System.out.println("Promotional Offer Records Loaded Successfully.");
    }

    public void generateReport() {
        System.out.println("\n===== MARKETING ACTIVITY REPORT =====");
        System.out.println("Report Period: " + reportPeriod);
        System.out.println("Total Campaigns: " + totalCampaigns);
        System.out.println("Total Offers: " + totalOffers);
        System.out.println("Total Advertisements: " + totalAdvertisements);
        System.out.println("Total Social Media Posts: " + totalSocialMediaPosts);

        System.out.println("Marketing Report Generated Successfully.");
    }

    public void saveReport() {
        System.out.println("Marketing Activity Report Saved Successfully.");
        System.out.println("==================================");
    }
}