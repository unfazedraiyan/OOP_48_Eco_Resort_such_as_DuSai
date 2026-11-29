
package com.example.oop_48_eco_resort_such_as_dusai;

public class Activity {

    private String activityId;
    private String activityName;
    private String category;
    private String description;
    private String schedule;
    private int duration;
    private double price;
    private int availableCapacity;

    public Activity() {
    }

    public Activity(String activityId, String activityName, String category,
                    String description, String schedule, int duration,
                    double price, int availableCapacity) {
        this.activityId = activityId;
        this.activityName = activityName;
        this.category = category;
        this.description = description;
        this.schedule = schedule;
        this.duration = duration;
        this.price = price;
        this.availableCapacity = availableCapacity;
    }

    public String getActivityId() {
        return activityId;
    }

    public void setActivityId(String activityId) {
        this.activityId = activityId;
    }

    public String getActivityName() {
        return activityName;
    }

    public void setActivityName(String activityName) {
        this.activityName = activityName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getSchedule() {
        return schedule;
    }

    public void setSchedule(String schedule) {
        this.schedule = schedule;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getAvailableCapacity() {
        return availableCapacity;
    }

    public void setAvailableCapacity(int availableCapacity) {
        this.availableCapacity = availableCapacity;
    }

    @Override
    public String toString() {
        return "Activity{" +
                "activityId='" + activityId + '\'' +
                ", activityName='" + activityName + '\'' +
                ", category='" + category + '\'' +
                ", description='" + description + '\'' +
                ", schedule='" + schedule + '\'' +
                ", duration=" + duration +
                ", price=" + price +
                ", availableCapacity=" + availableCapacity +
                '}';
    }
}

