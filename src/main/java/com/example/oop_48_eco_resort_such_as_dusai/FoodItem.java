package com.example.oop_48_eco_resort_such_as_dusai;

public class FoodItem {
    private int foodItemId;
    private String itemName;
    private String category;
    private double price;
    private boolean available;


    public FoodItem() {
    }

    public FoodItem(int foodItemId, String itemName, String category,
                    double price, boolean available) {

        this.foodItemId = foodItemId;
        this.itemName = itemName;
        this.category = category;
        this.price = price;
        this.available = available;
    }

    public int getFoodItemId() {
        return foodItemId;
    }

    public void setFoodItemId(int foodItemId) {
        this.foodItemId = foodItemId;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public void updatePrice(double newPrice) {
        this.price = newPrice;
    }

    public void updateAvailability(boolean available) {
        this.available = available;
    }

    @Override
    public String toString() {
        return "FoodItem{" +
                "foodItemId=" + foodItemId +
                ", itemName='" + itemName + '\'' +
                ", category='" + category + '\'' +
                ", price=" + price +
                ", available=" + available +
                '}';
    }

}
