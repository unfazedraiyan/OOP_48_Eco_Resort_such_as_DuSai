package com.example.oop_48_eco_resort_such_as_dusai;

import java.util.ArrayList;

public class Expense {

    private String category;
    private double amount;
    private String expenseDate;
    private String description;

    private static ArrayList<Expense> expenseRecords = new ArrayList<>();

    public Expense(String category, double amount, String expenseDate, String description) {
        this.category = category;
        this.amount = amount;
        this.expenseDate = expenseDate;
        this.description = description;
    }

    public boolean saveExpense() {

        if (amount <= 0) {
            System.out.println("Invalid expense amount!");
            return false;
        }

        if (category == null || category.isEmpty()) {
            System.out.println("Expense category is required!");
            return false;
        }

        if (expenseDate == null || expenseDate.isEmpty()) {
            System.out.println("Expense date is required!");
            return false;
        }

        expenseRecords.add(this);

        System.out.println("Expense saved successfully!");
        return true;
    }

    public void displayExpenseInfo() {

        System.out.println("===== EXPENSE INFORMATION =====");
        System.out.println("Category: " + category);
        System.out.println("Amount: " + amount);
        System.out.println("Date: " + expenseDate);
        System.out.println("Description: " + description);
        System.out.println("=============================");
    }

    public static void displayAllExpenses() {

        System.out.println("===== ALL EXPENSE RECORDS =====");

        for (Expense expense : expenseRecords) {
            expense.displayExpenseInfo();
        }
    }
}