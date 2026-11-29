package com.example.oop_48_eco_resort_such_as_dusai;

public class Advertisement {

    private String title;
    private String description;
    private String imageName;
    private String publicationDate;
    private String marketingChannel;

    public Advertisement(String title, String description,
                         String imageName, String publicationDate,
                         String marketingChannel) {

        this.title = title;
        this.description = description;
        this.imageName = imageName;
        this.publicationDate = publicationDate;
        this.marketingChannel = marketingChannel;
    }

    public void publishAdvertisement() {
        if (title.isEmpty()) {
            System.out.println("Advertisement title is required!");
        } else {
            System.out.println("Advertisement Published Successfully.");
        }
    }

    public void displayAdvertisement() {
        System.out.println("Advertisement Title: " + title);
        System.out.println("Description: " + description);
        System.out.println("Image: " + imageName);
        System.out.println("Publication Date: " + publicationDate);
        System.out.println("Marketing Channel: " + marketingChannel);
        System.out.println("==============================");
    }
}