package com.example.oop_48_eco_resort_such_as_dusai.visitor;

import java.io.Serializable;

public class Inquiry implements Serializable {
    private String name, phone, email, category, subject, message, referenceNo;

    public Inquiry(String name, String phone, String email, String category, String subject, String message, String referenceNo) {
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.category = category;
        this.subject = subject;
        this.message = message;
        this.referenceNo = referenceNo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getReferenceNo() {
        return referenceNo;
    }

    public void setReferenceNo(String referenceNo) {
        this.referenceNo = referenceNo;
    }
}
