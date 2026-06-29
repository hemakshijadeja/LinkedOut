package com.linkedout.model;

public class Contact{
    private int id;
    private int companyId;
    private String name;
    private String designation;
    private String howYouKnow;
    private String linkedinUrl;

    public Contact(){}

    public Contact(int companyId, String name, String designation, String howYouKnow, String linkedinUrl){
        this.companyId = companyId;
        this.name = name;
        this.designation = designation;
        this.howYouKnow = howYouKnow;
        this.linkedinUrl = linkedinUrl;
    }

    public int getId() {
        return id;
    }

    public int getCompanyId() {
        return companyId;
    }

    public void setCompanyId(int companyId) {
        this.companyId = companyId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public String getHowYouKnow() {
        return howYouKnow;
    }

    public void setHowYouKnow(String howYouKnow) {
        this.howYouKnow = howYouKnow;
    }

    public String getLinkedinUrl() {
        return linkedinUrl;
    }

    public void setLinkedinUrl(String linkedinUrl) {
        this.linkedinUrl = linkedinUrl;
    }

    public void setId(int id) {this.id = id; }
}
