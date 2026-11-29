package com.example.oop_48_eco_resort_such_as_dusai;

import java.time.LocalDate;

public class Complaint {

    private String complaintId;
    private Guest guest;
    private String category;
    private String description;
    private String department;
    private String complaintStatus;
    private String resolutionDetails;
    private LocalDate submissionDate;

    public Complaint() {
    }

    public Complaint(String complaintId, Guest guest, String category,
                     String description, String department,
                     String complaintStatus, String resolutionDetails,
                     LocalDate submissionDate) {
        this.complaintId = complaintId;
        this.guest = guest;
        this.category = category;
        this.description = description;
        this.department = department;
        this.complaintStatus = complaintStatus;
        this.resolutionDetails = resolutionDetails;
        this.submissionDate = submissionDate;
    }

    public String getComplaintId() {
        return complaintId;
    }

    public void setComplaintId(String complaintId) {
        this.complaintId = complaintId;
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getComplaintStatus() {
        return complaintStatus;
    }

    public void setComplaintStatus(String complaintStatus) {
        this.complaintStatus = complaintStatus;
    }

    public String getResolutionDetails() {
        return resolutionDetails;
    }

    public void setResolutionDetails(String resolutionDetails) {
        this.resolutionDetails = resolutionDetails;
    }

    public LocalDate getSubmissionDate() {
        return submissionDate;
    }

    public void setSubmissionDate(LocalDate submissionDate) {
        this.submissionDate = submissionDate;
    }

    @Override
    public String toString() {
        return "Complaint{" +
                "complaintId='" + complaintId + '\'' +
                ", category='" + category + '\'' +
                ", description='" + description + '\'' +
                ", department='" + department + '\'' +
                ", complaintStatus='" + complaintStatus + '\'' +
                ", resolutionDetails='" + resolutionDetails + '\'' +
                ", submissionDate=" + submissionDate +
                '}';
    }
}

