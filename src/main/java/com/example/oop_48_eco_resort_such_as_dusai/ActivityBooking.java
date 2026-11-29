package com.example.oop_48_eco_resort_such_as_dusai;

import java.time.LocalDate;

public class ActivityBooking {

    private String bookingId;
    private Guest guest;
    private Activity activity;
    private LocalDate bookingDate;
    private String timeSlot;
    private int numberOfParticipants;
    private double totalAmount;
    private String bookingStatus;

    public ActivityBooking() {
    }

    public ActivityBooking(String bookingId, Guest guest, Activity activity,
                           LocalDate bookingDate, String timeSlot,
                           int numberOfParticipants, double totalAmount,
                           String bookingStatus) {
        this.bookingId = bookingId;
        this.guest = guest;
        this.activity = activity;
        this.bookingDate = bookingDate;
        this.timeSlot = timeSlot;
        this.numberOfParticipants = numberOfParticipants;
        this.totalAmount = totalAmount;
        this.bookingStatus = bookingStatus;
    }

    public String getBookingId() {
        return bookingId;
    }

    public void setBookingId(String bookingId) {
        this.bookingId = bookingId;
    }

    public Guest getGuest() {
        return guest;
    }

    public void setGuest(Guest guest) {
        this.guest = guest;
    }

    public Activity getActivity() {
        return activity;
    }

    public void setActivity(Activity activity) {
        this.activity = activity;
    }

    public LocalDate getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(LocalDate bookingDate) {
        this.bookingDate = bookingDate;
    }

    public String getTimeSlot() {
        return timeSlot;
    }

    public void setTimeSlot(String timeSlot) {
        this.timeSlot = timeSlot;
    }

    public int getNumberOfParticipants() {
        return numberOfParticipants;
    }

    public void setNumberOfParticipants(int numberOfParticipants) {
        this.numberOfParticipants = numberOfParticipants;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getBookingStatus() {
        return bookingStatus;
    }

    public void setBookingStatus(String bookingStatus) {
        this.bookingStatus = bookingStatus;
    }

    @Override
    public String toString() {
        return "ActivityBooking{" +
                "bookingId='" + bookingId + '\'' +
                ", bookingDate=" + bookingDate +
                ", timeSlot='" + timeSlot + '\'' +
                ", numberOfParticipants=" + numberOfParticipants +
                ", totalAmount=" + totalAmount +
                ", bookingStatus='" + bookingStatus + '\'' +
                '}';
    }
}

