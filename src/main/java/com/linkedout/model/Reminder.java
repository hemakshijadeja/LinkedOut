package com.linkedout.model;

import java.sql.Date;

public class Reminder {
    public enum Status {pending, done};

    private int id;
    private int applicationId;
    private Date folowUpDate;
    private String message;
    private Status status;

    public Reminder(){}
    public Reminder(int applicationId, Date folowUpDate, String message){
        this.applicationId = applicationId;
        this.folowUpDate = folowUpDate;
        this.message = message;
        this.status = Status.pending;
    }
    public Reminder(int applicationId, Date folowUpDate, String message, Status status){
        this.applicationId = applicationId;
        this.folowUpDate = folowUpDate;
        this.message = message;
        this.status = status;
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

    public Date getFolowUpDate() {
        return folowUpDate;
    }

    public void setFolowUpDate(Date folowUpDate) {
        this.folowUpDate = folowUpDate;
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
}
