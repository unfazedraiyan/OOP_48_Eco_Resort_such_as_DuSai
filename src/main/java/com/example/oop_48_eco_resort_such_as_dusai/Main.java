package com.example.oop_48_eco_resort_such_as_dusai;

public class Main {

    public static void main(String[] args) {

        MonthlyAccountReport report = new MonthlyAccountReport(
                "November",
                2026,
                150000,
                85000
        );

        report.loadTransactions();

        report.displayIncome();

        report.displayExpenses();

        report.generateReport();

        report.saveReport();
    }
}