package com.example.oop_48_eco_resort_such_as_dusai;

import java.time.LocalDate;

public class Feedback {

    private int feedbackId;
    private Guest guest;
    private String category;
    private int rating;
    private String comments;
    private LocalDate submissionDate;

    public Feedback() {
    }

    public Feedback(int feedbackId, Guest guest, String category, int rating, String comments, LocalDate submissionDate) {
        this.feedbackId = feedbackId;
        this.guest = guest;
        this.category = category;
        this.rating = rating;
        this.comments = comments;
        this.submissionDate = submissionDate;
    }

    public int getFeedbackId() {
        return feedbackId;
    }

    public void setFeedbackId(int feedbackId) {
        this.feedbackId = feedbackId;
    }

    public Guest getGuest() {
        return guest;
    }

    public void setGuest(Guest guest) {
        this.guest = guest;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    public LocalDate getSubmissionDate() {
        return submissionDate;
    }

    public void setSubmissionDate(LocalDate submissionDate) {
        this.submissionDate = submissionDate;
    }

    @Override
    public String toString() {
        return "Feedback{" +
                "feedbackId=" + feedbackId +
                ", guest=" + guest +
                ", category='" + category + '\'' +
                ", rating=" + rating +
                ", comments='" + comments + '\'' +
                ", submissionDate=" + submissionDate +
                '}';
    }
}
