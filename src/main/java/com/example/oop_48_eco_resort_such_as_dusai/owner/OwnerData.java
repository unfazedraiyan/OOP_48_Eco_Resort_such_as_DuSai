package com.example.oop_48_eco_resort_such_as_dusai.owner;

import com.example.oop_48_eco_resort_such_as_dusai.DataManager;

import java.time.LocalDate;
import java.util.List;

public class OwnerData {

    public static List<Reservation> getReservations() {
        List<Reservation> list = DataManager.getList("data/reservations.bin");
        if (list.isEmpty()) {
            LocalDate today = LocalDate.now();
            list.add(new Reservation("BK-1001", "Standard Room", "Confirmed", today.minusDays(3).toString(), today.plusDays(1).toString()));
            list.add(new Reservation("BK-1002", "Standard Room", "Confirmed", today.minusDays(1).toString(), today.plusDays(2).toString()));
            list.add(new Reservation("BK-1003", "Deluxe Room", "Confirmed", today.minusDays(2).toString(), today.plusDays(2).toString()));
            list.add(new Reservation("BK-1004", "Eco Cottage", "Confirmed", today.toString(), today.plusDays(3).toString()));
            list.add(new Reservation("BK-1005", "Family Suite", "Confirmed", today.minusDays(1).toString(), today.plusDays(1).toString()));
            list.add(new Reservation("BK-1006", "Standard Room", "Pending", today.toString(), today.plusDays(2).toString()));
            list.add(new Reservation("BK-1007", "Deluxe Room", "Pending", today.plusDays(2).toString(), today.plusDays(4).toString()));
            list.add(new Reservation("BK-1008", "Eco Cottage", "Cancelled", today.minusDays(1).toString(), today.plusDays(1).toString()));
            list.add(new Reservation("BK-1009", "Deluxe Room", "Confirmed", today.plusDays(3).toString(), today.plusDays(5).toString()));
            list.add(new Reservation("BK-1010", "Standard Room", "Confirmed", today.minusDays(12).toString(), today.minusDays(9).toString()));
            list.add(new Reservation("BK-1011", "Deluxe Room", "Confirmed", today.minusDays(10).toString(), today.minusDays(7).toString()));
            list.add(new Reservation("BK-1012", "Eco Cottage", "Cancelled", today.minusDays(8).toString(), today.minusDays(5).toString()));
            list.add(new Reservation("BK-1013", "Family Suite", "Confirmed", today.minusDays(20).toString(), today.minusDays(16).toString()));
            list.add(new Reservation("BK-1014", "Standard Room", "Confirmed", today.minusDays(25).toString(), today.minusDays(22).toString()));
            DataManager.saveList("data/reservations.bin", list);
        }
        return list;
    }

    public static List<Feedback> getFeedback() {
        List<Feedback> list = DataManager.getList("data/feedback.bin");
        if (list.isEmpty()) {
            LocalDate today = LocalDate.now();
            list.add(new Feedback("Anika Rahman", "5", "Room", "Resolved", "Very clean room and a beautiful view.", today.minusDays(2).toString()));
            list.add(new Feedback("Tanvir Ahmed", "4", "Dining", "Resolved", "Tasty food but the service was a bit slow.", today.minusDays(5).toString()));
            list.add(new Feedback("Mitu Akter", "5", "Activities", "Resolved", "The jungle trekking was the best part of our trip.", today.minusDays(9).toString()));
            list.add(new Feedback("Sohel Rana", "2", "Room", "Pending", "The air conditioner in our room was not working well.", today.minusDays(12).toString()));
            list.add(new Feedback("Nusrat Jahan", "4", "Activities", "Resolved", "Boat ride was great, life jackets were clean.", today.minusDays(15).toString()));
            list.add(new Feedback("Imran Hossain", "3", "Dining", "Pending", "Breakfast menu needs more variety.", today.minusDays(20).toString()));
            list.add(new Feedback("Rafiq Chowdhury", "4", "Room", "Resolved", "Quiet and peaceful stay.", today.minusDays(45).toString()));
            DataManager.saveList("data/feedback.bin", list);
        }
        return list;
    }

    public static List<FinanceItem> getIncome() {
        List<FinanceItem> list = DataManager.getList("data/income.bin");
        if (list.isEmpty()) {
            list.add(new FinanceItem("Rooms", "480000"));
            list.add(new FinanceItem("Restaurant", "150000"));
            list.add(new FinanceItem("Activities", "90000"));
            list.add(new FinanceItem("Other Services", "35000"));
            DataManager.saveList("data/income.bin", list);
        }
        return list;
    }

    public static List<FinanceItem> getExpenses() {
        List<FinanceItem> list = DataManager.getList("data/expenses.bin");
        if (list.isEmpty()) {
            list.add(new FinanceItem("Salaries", "260000"));
            list.add(new FinanceItem("Utilities", "70000"));
            list.add(new FinanceItem("Food Supplies", "80000"));
            list.add(new FinanceItem("Maintenance", "45000"));
            DataManager.saveList("data/expenses.bin", list);
        }
        return list;
    }
}
