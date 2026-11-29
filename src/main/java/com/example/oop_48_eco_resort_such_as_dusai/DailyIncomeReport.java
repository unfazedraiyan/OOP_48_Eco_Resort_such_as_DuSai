package com.example.oop_48_eco_resort_such_as_dusai;

public class DailyIncomeReport {

    private String reportDate;
    private double roomIncome;
    private double restaurantIncome;
    private double serviceIncome;

    public DailyIncomeReport(String reportDate,
                             double roomIncome,
                             double restaurantIncome,
                             double serviceIncome) {

        this.reportDate = reportDate;
        this.roomIncome = roomIncome;
        this.restaurantIncome = restaurantIncome;
        this.serviceIncome = serviceIncome;
    }

    public double calculateTotalIncome() {
        return roomIncome + restaurantIncome + serviceIncome;
    }

    public void generateReport() {

        System.out.println("===== DAILY INCOME REPORT =====");
        System.out.println("Report Date: " + reportDate);
        System.out.println("------------------------------");

        System.out.println("Room Income: " + roomIncome);
        System.out.println("Restaurant Income: " + restaurantIncome);
        System.out.println("Service Income: " + serviceIncome);

        System.out.println("------------------------------");
        System.out.println("Total Daily Income: " + calculateTotalIncome());
        System.out.println("==============================");
    }
}