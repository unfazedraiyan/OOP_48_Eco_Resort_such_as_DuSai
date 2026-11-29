package com.example.oop_48_eco_resort_such_as_dusai;

import java.time.LocalDate;

public class Invoice {

    private String invoiceId;
    private Guest guest;
    private Reservation reservation;
    private double roomCharge;
    private double foodCharge;
    private double activityCharge;
    private double additionalServiceCharge;
    private double totalAmount;
    private String paymentStatus;
    private LocalDate invoiceDate;

    public Invoice() {
    }

    public Invoice(String invoiceId, Guest guest, Reservation reservation,
                   double roomCharge, double foodCharge,
                   double activityCharge, double additionalServiceCharge,
                   double totalAmount, String paymentStatus,
                   LocalDate invoiceDate) {

        this.invoiceId = invoiceId;
        this.guest = guest;
        this.reservation = reservation;
        this.roomCharge = roomCharge;
        this.foodCharge = foodCharge;
        this.activityCharge = activityCharge;
        this.additionalServiceCharge = additionalServiceCharge;
        this.paymentStatus = paymentStatus;
        this.invoiceDate = invoiceDate;

        calculateTotal();
    }

    public String getInvoiceId() {
        return invoiceId;
    }

    public void setInvoiceId(String invoiceId) {
        this.invoiceId = invoiceId;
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

    public double getRoomCharge() {
        return roomCharge;
    }

    public void setRoomCharge(double roomCharge) {
        this.roomCharge = roomCharge;
    }

    public double getFoodCharge() {
        return foodCharge;
    }

    public void setFoodCharge(double foodCharge) {
        this.foodCharge = foodCharge;
    }

    public double getActivityCharge() {
        return activityCharge;
    }

    public void setActivityCharge(double activityCharge) {
        this.activityCharge = activityCharge;
    }

    public double getAdditionalServiceCharge() {
        return additionalServiceCharge;
    }

    public void setAdditionalServiceCharge(double additionalServiceCharge) {
        this.additionalServiceCharge = additionalServiceCharge;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public LocalDate getInvoiceDate() {
        return invoiceDate;
    }

    public void setInvoiceDate(LocalDate invoiceDate) {
        this.invoiceDate = invoiceDate;
    }

    public void calculateTotal() {
        totalAmount = roomCharge + foodCharge + activityCharge
                + additionalServiceCharge;
    }

    @Override
    public String toString() {
        return "Invoice{" +
                "invoiceId='" + invoiceId + '\'' +
                ", roomCharge=" + roomCharge +
                ", foodCharge=" + foodCharge +
                ", activityCharge=" + activityCharge +
                ", additionalServiceCharge=" + additionalServiceCharge +
                ", totalAmount=" + totalAmount +
                ", paymentStatus='" + paymentStatus + '\'' +
                ", invoiceDate=" + invoiceDate +
                '}';
    }
}
