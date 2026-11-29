package com.example.oop_48_eco_resort_such_as_dusai;

public class PaymentReceipt {

    private String receiptId;
    private String bookingId;
    private String guestName;
    private double paymentAmount;
    private String paymentMethod;

    public PaymentReceipt(String receiptId, String bookingId,
                          String guestName, double paymentAmount,
                          String paymentMethod) {

        this.receiptId = receiptId;
        this.bookingId = bookingId;
        this.guestName = guestName;
        this.paymentAmount = paymentAmount;
        this.paymentMethod = paymentMethod;
    }

    public void generateReceipt() {
        System.out.println("Receipt prepared successfully.");
    }

    public void displayReceiptPreview() {
        System.out.println("\n===== PAYMENT RECEIPT PREVIEW =====");
        System.out.println("Receipt ID: " + receiptId);
        System.out.println("Booking ID: " + bookingId);
        System.out.println("Guest Name: " + guestName);
        System.out.println("Payment Amount: " + paymentAmount);
        System.out.println("Payment Method: " + paymentMethod);
        System.out.println("=================================");
    }

    public void confirmReceipt() {
        System.out.println("Receipt confirmed successfully!");
    }

    public void saveReceipt() {
        System.out.println("Receipt saved successfully.");
    }
}