package com.example.oop_48_eco_resort_such_as_dusai;

public class Accountant {

    private String name;
    private double salary;

    public Accountant(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public void displayInfo() {
        System.out.println("Accountant Name: " + name);
        System.out.println("Salary: " + salary);
    }
}