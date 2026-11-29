package com.example.oop_48_eco_resort_such_as_dusai;

public class ServiceTransaction {

    private String transactionId;
    private String guestName;
    private String serviceName;
    private double totalBill;
    private double paidAmount;
    private String paymentMethod;

    public ServiceTransaction(String transactionId,
                              String guestName,
                              String serviceName,
                              double totalBill) {

        this.transactionId = transactionId;
        this.guestName = guestName;
        this.serviceName = serviceName;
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

        System.out.println("Service payment recorded successfully!");
    }

    public double calculateDue() {
        return totalBill - paidAmount;
    }

    public void displayTransactionInfo() {

        System.out.println("===== SERVICE TRANSACTION =====");
        System.out.println("Transaction ID: " + transactionId);
        System.out.println("Guest Name: " + guestName);
        System.out.println("Service Name: " + serviceName);
        System.out.println("Total Bill: " + totalBill);
        System.out.println("Paid Amount: " + paidAmount);
        System.out.println("Due Amount: " + calculateDue());
        System.out.println("Payment Method: " + paymentMethod);
        System.out.println("=============================");
    }
}