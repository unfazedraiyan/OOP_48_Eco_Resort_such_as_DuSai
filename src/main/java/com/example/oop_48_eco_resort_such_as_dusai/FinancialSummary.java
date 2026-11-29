package com.example.oop_48_eco_resort_such_as_dusai;

public class FinancialSummary {

    private String selectedMonth;
    private double totalIncome;
    private double totalExpenses;
    private double balance;

    public FinancialSummary(String selectedMonth, double totalIncome, double totalExpenses) {
        this.selectedMonth = selectedMonth;
        this.totalIncome = totalIncome;
        this.totalExpenses = totalExpenses;
        this.balance = 0;
    }

    public void loadRecords() {
        System.out.println("Financial records loaded successfully!");
    }

    public void displayTotalIncome() {
        System.out.println("Total Income: " + totalIncome);
    }

    public void displayTotalExpenses() {
        System.out.println("Total Expenses: " + totalExpenses);
    }

    public void calculateBalance() {
        balance = totalIncome - totalExpenses;
    }

    public void displaySummary() {
        System.out.println("===== FINANCIAL SUMMARY =====");
        System.out.println("Selected Month: " + selectedMonth);
        System.out.println("Total Income: " + totalIncome);
        System.out.println("Total Expenses: " + totalExpenses);
        System.out.println("Balance: " + balance);

        if (balance >= 0) {
            System.out.println("Status: Profit");
        } else {
            System.out.println("Status: Loss");
        }

        System.out.println("===========================");
    }
}