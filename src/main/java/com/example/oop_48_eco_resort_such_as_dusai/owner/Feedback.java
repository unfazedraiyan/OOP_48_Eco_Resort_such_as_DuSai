package com.example.oop_48_eco_resort_such_as_dusai.owner;

import java.io.Serializable;

public class Feedback implements Serializable {
    private String guest, rating, category, status, comment, date;

    public Feedback(String guest, String rating, String category, String status, String comment, String date) {
        this.guest = guest;
        this.rating = rating;
        this.category = category;
        this.status = status;
        this.comment = comment;
        this.date = date;
    }

    public String getGuest() {
        return guest;
    }

    public void setGuest(String guest) {
        this.guest = guest;
    }

    public String getRating() {
        return rating;
    }

    public void setRating(String rating) {
        this.rating = rating;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }
}
