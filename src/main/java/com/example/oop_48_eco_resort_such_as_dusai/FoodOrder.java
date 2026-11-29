package com.example.oop_48_eco_resort_such_as_dusai;

import java.time.LocalDateTime;
import java.util.ArrayList;

public class FoodOrder {

    private int orderId;
    private Guest guest;
    private Reservation reservation;
    private LocalDateTime orderDate;
    private String status;
    private double totalAmount;

    private ArrayList<FoodOrderItem> items = new ArrayList<>();

    public FoodOrder() {
    }

    public FoodOrder(int orderId, Guest guest, Reservation reservation,
                     LocalDateTime orderDate, String status, double totalAmount,
                     ArrayList<FoodOrderItem> items) {

        this.orderId = orderId;
        this.guest = guest;
        this.reservation = reservation;
        this.orderDate = orderDate;
        this.status = status;
        this.totalAmount = totalAmount;
        this.items = (items != null) ? items : new ArrayList<>();
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public Guest getGuest() {
        return guest;
    }

    public void setGuest(Guest guest) {
        this.guest = guest;
    }

    public Reservation getReservation() {
        return reservation;
    }

    public void setReservation(Reservation reservation) {
        this.reservation = reservation;
    }

    public LocalDateTime getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(LocalDateTime orderDate) {
        this.orderDate = orderDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public ArrayList<FoodOrderItem> getItems() {
        return items;
    }

    public void setItems(ArrayList<FoodOrderItem> items) {
        this.items = (items != null) ? items : new ArrayList<>();
    }

    public void addItem(FoodOrderItem item) {
        items.add(item);
        calculateTotal();
    }

    public void removeItem(FoodOrderItem item) {
        items.remove(item);
        calculateTotal();
    }

    public double calculateTotal() {
        totalAmount = 0;

        for (FoodOrderItem item : items) {
            totalAmount = totalAmount + item.calculateSubtotal();
        }

        return totalAmount;
    }

    @Override
    public String toString() {
        return "FoodOrder{" +
                "orderId=" + orderId +
                ", guest=" + guest +
                ", reservation=" + reservation +
                ", orderDate=" + orderDate +
                ", status='" + status + '\'' +
                ", totalAmount=" + totalAmount +
                ", items=" + items +
                '}';
    }
}
