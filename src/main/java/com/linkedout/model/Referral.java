package com.linkedout.model;

public class Referral {
    private int id;
    private int applicationId;
    private int contactId;

    public Referral(){}

    public Referral(int applicationId, int contactId){
        this.applicationId = applicationId;
        this.contactId = contactId;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(int applicationId) {
        this.applicationId = applicationId;
    }

    public int getContactId() {
        return contactId;
    }

    public void setContactId(int contactId) {
        this.contactId = contactId;
    }
}
