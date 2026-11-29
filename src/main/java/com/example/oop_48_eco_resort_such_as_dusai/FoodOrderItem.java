package com.example.oop_48_eco_resort_such_as_dusai;

public class FoodOrderItem {

    private int orderItemId;
    private FoodOrder foodOrder;
    private FoodItem foodItem;
    private int quantity;
    private double unitPrice;

    public FoodOrderItem() {
    }

    public FoodOrderItem(int orderItemId, FoodOrder foodOrder,
                         FoodItem foodItem, int quantity, double unitPrice) {
        this.orderItemId = orderItemId;
        this.foodOrder = foodOrder;
        this.foodItem = foodItem;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    public int getOrderItemId() {
        return orderItemId;
    }

    public void setOrderItemId(int orderItemId) {
        this.orderItemId = orderItemId;
    }

    public FoodOrder getFoodOrder() {
        return foodOrder;
    }

    public void setFoodOrder(FoodOrder foodOrder) {
        this.foodOrder = foodOrder;
    }

    public FoodItem getFoodItem() {
        return foodItem;
    }

    public void setFoodItem(FoodItem foodItem) {
        this.foodItem = foodItem;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }

    public double calculateSubtotal() {
        return quantity * unitPrice;
    }

    @Override
    public String toString() {
        return "FoodOrderItem{" +
                "orderItemId=" + orderItemId +
                ", quantity=" + quantity +
                ", unitPrice=" + unitPrice +
                '}';
    }
}
