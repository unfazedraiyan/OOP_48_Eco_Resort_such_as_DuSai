package com.example.oop_48_eco_resort_such_as_dusai.visitor;

import java.io.Serializable;

public class Offer implements Serializable {
    private String name, validity, status, terms, packageDetails;

    public Offer(String name, String validity, String status, String terms, String packageDetails) {
        this.name = name;
        this.validity = validity;
        this.status = status;
        this.terms = terms;
        this.packageDetails = packageDetails;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getValidity() {
        return validity;
    }

    public void setValidity(String validity) {
        this.validity = validity;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getTerms() {
        return terms;
    }

    public void setTerms(String terms) {
        this.terms = terms;
    }

    public String getPackageDetails() {
        return packageDetails;
    }

    public void setPackageDetails(String packageDetails) {
        this.packageDetails = packageDetails;
    }
}
