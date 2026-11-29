package com.example.oop_48_eco_resort_such_as_dusai;

public class SocialMediaPost {

    private String platform;
    private String caption;
    private String imageName;
    private String postDate;

    public SocialMediaPost(String platform, String caption,
                           String imageName, String postDate) {

        this.platform = platform;
        this.caption = caption;
        this.imageName = imageName;
        this.postDate = postDate;
    }

    public void publishPost() {
        if (caption.isEmpty()) {
            System.out.println("Caption cannot be empty!");
        } else {
            System.out.println("Social Media Post Published Successfully.");
        }
    }

    public void displayPost() {
        System.out.println("Platform: " + platform);
        System.out.println("Caption: " + caption);
        System.out.println("Image: " + imageName);
        System.out.println("Post Date: " + postDate);
        System.out.println("==============================");
    }
}