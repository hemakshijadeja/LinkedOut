package com.linkedout.model;

import java.sql.Date;

public class Reminder{
    public enum Status{pending, done}

    private int id;
    private int applicationId;
    private Date followUpDate;
    private String message;
    private Status status;

    public Reminder(){}
    public Reminder(int applicationId, Date followUpDate, String message, Status status){
        this.applicationId = applicationId;
        this.followUpDate = followUpDate;
        this.message = message;
        this.status = status;
    }

    public Reminder(int applicationId, Date followUpDate, String message){
        this.applicationId = applicationId;
        this.followUpDate = followUpDate;
        this.message = message;
        this.status = Status.pending;
    }

    public int getId() {
        return id;
    }

    public int getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(int applicationId) {
        this.applicationId = applicationId;
    }

    public Date getFollowUpDate() {
        return followUpDate;
    }

    public void setFollowUpDate(Date followUpDate) {
        this.followUpDate = followUpDate;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public void setId(int id){this.id = id;}
}
