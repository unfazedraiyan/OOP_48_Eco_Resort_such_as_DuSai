package com.example.oop_48_eco_resort_such_as_dusai;

public class RoomPayment {

    private String bookingId;
    private String guestName;
    private double totalBill;
    private double paidAmount;
    private String paymentMethod;

    public RoomPayment(String bookingId, String guestName, double totalBill) {
        this.bookingId = bookingId;
        this.guestName = guestName;
        this.totalBill = totalBill;
        this.paidAmount = 0;
        this.paymentMethod = "Not Paid";
    }

    public void recordPayment(double amount, String method) {

        if (amount <= 0) {
            System.out.println("Invalid payment amount!");
            return;
        }

        if (amount > (totalBill - paidAmount)) {
            System.out.println("Payment exceeds due amount!");
            return;
        }

        paidAmount += amount;
        paymentMethod = method;

        System.out.println("Payment recorded successfully!");
    }

    public void displayPaymentInfo() {
        System.out.println("Booking ID: " + bookingId);
        System.out.println("Guest Name: " + guestName);
        System.out.println("Total Bill: " + totalBill);
        System.out.println("Paid Amount: " + paidAmount);
        System.out.println("Due Amount: " + (totalBill - paidAmount));
        System.out.println("Payment Method: " + paymentMethod);
    }
}