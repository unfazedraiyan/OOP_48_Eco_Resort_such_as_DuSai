package com.example.oop_48_eco_resort_such_as_dusai;

import java.time.LocalDate;

public class ServiceRequest {

    private String requestId;
    private Guest guest;
    private String serviceType;
    private String serviceDetails;
    private String preferredTime;
    private String department;
    private String requestStatus;
    private LocalDate requestDate;

    public ServiceRequest() {
    }

    public ServiceRequest(String requestId, Guest guest, String serviceType, String serviceDetails, String preferredTime, String department, String requestStatus, LocalDate requestDate) {
        this.requestId = requestId;
        this.guest = guest;
        this.serviceType = serviceType;
        this.serviceDetails = serviceDetails;
        this.preferredTime = preferredTime;
        this.department = department;
        this.requestStatus = requestStatus;
        this.requestDate = requestDate;
    }

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public Guest getGuest() {
        return guest;
    }

    public void setGuest(Guest guest) {
        this.guest = guest;
    }

    public String getServiceType() {
        return serviceType;
    }

    public void setServiceType(String serviceType) {
        this.serviceType = serviceType;
    }

    public String getServiceDetails() {
        return serviceDetails;
    }

    public void setServiceDetails(String serviceDetails) {
        this.serviceDetails = serviceDetails;
    }

    public String getPreferredTime() {
        return preferredTime;
    }

    public void setPreferredTime(String preferredTime) {
        this.preferredTime = preferredTime;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getRequestStatus() {
        return requestStatus;
    }

    public void setRequestStatus(String requestStatus) {
        this.requestStatus = requestStatus;
    }

    public LocalDate getRequestDate() {
        return requestDate;
    }

    public void setRequestDate(LocalDate requestDate) {
        this.requestDate = requestDate;
    }

    @Override
    public String toString() {
        return "ServiceRequest{" +
                "requestId='" + requestId + '\'' +
                ", guest=" + guest +
                ", serviceType='" + serviceType + '\'' +
                ", serviceDetails='" + serviceDetails + '\'' +
                ", preferredTime='" + preferredTime + '\'' +
                ", department='" + department + '\'' +
                ", requestStatus='" + requestStatus + '\'' +
                ", requestDate=" + requestDate +
                '}';
    }
}
