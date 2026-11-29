package com.example.oop_48_eco_resort_such_as_dusai.owner;

import java.io.Serializable;

public class Reservation implements Serializable {
    private String bookingId, roomCategory, status, checkIn, checkOut;

    public Reservation(String bookingId, String roomCategory, String status, String checkIn, String checkOut) {
        this.bookingId = bookingId;
        this.roomCategory = roomCategory;
        this.status = status;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
    }

    public String getBookingId() {
        return bookingId;
    }

    public void setBookingId(String bookingId) {
        this.bookingId = bookingId;
    }

    public String getRoomCategory() {
        return roomCategory;
    }

    public void setRoomCategory(String roomCategory) {
        this.roomCategory = roomCategory;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getCheckIn() {
        return checkIn;
    }

    public void setCheckIn(String checkIn) {
        this.checkIn = checkIn;
    }

    public String getCheckOut() {
        return checkOut;
    }

    public void setCheckOut(String checkOut) {
        this.checkOut = checkOut;
    }
}
