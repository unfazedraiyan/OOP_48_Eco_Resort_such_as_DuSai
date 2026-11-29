package com.example.oop_48_eco_resort_such_as_dusai;

public class MonthlyAccountReport {

    private String month;
    private int year;
    private double totalIncome;
    private double totalExpenses;
    private double balance;

    public MonthlyAccountReport(String month, int year,
                                double totalIncome,
                                double totalExpenses) {
        this.month = month;
        this.year = year;
        this.totalIncome = totalIncome;
        this.totalExpenses = totalExpenses;
        this.balance = totalIncome - totalExpenses;
    }

    public void loadTransactions() {
        System.out.println("Monthly financial records loaded successfully.");
    }

    public void displayIncome() {
        System.out.println("Total Income: " + totalIncome);
    }

    public void displayExpenses() {
        System.out.println("Total Expenses: " + totalExpenses);
    }

    public void generateReport() {
        System.out.println("\n===== MONTHLY ACCOUNT REPORT =====");
        System.out.println("Month: " + month);
        System.out.println("Year: " + year);
        System.out.println("Total Income: " + totalIncome);
        System.out.println("Total Expenses: " + totalExpenses);
        System.out.println("Net Balance: " + balance);

        if (balance >= 0) {
            System.out.println("Financial Status: Profit");
        } else {
            System.out.println("Financial Status: Loss");
        }

        System.out.println("================================");
    }

    public void saveReport() {
        System.out.println("Monthly report saved successfully.");
    }

    public void displayFinalReport() {
        generateReport();
        saveReport();
    }
}
