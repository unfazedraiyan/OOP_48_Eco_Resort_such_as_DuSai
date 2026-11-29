package com.example.oop_48_eco_resort_such_as_dusai;

public class DuePayment {

    private String bookingId;
    private String guestName;
    private double totalBill;
    private double paidAmount;

    public DuePayment(String bookingId, String guestName,
                      double totalBill, double paidAmount) {

        this.bookingId = bookingId;
        this.guestName = guestName;
        this.totalBill = totalBill;
        this.paidAmount = paidAmount;
    }

    public double calculateDue() {
        return totalBill - paidAmount;
    }

    public void displayDueInfo() {
        System.out.println("Booking ID: " + bookingId);
        System.out.println("Guest Name: " + guestName);
        System.out.println("Total Bill: " + totalBill);
        System.out.println("Paid Amount: " + paidAmount);
        System.out.println("Due Amount: " + calculateDue());
    }
}