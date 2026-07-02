package com.linkedout.model;

import java.sql.Date;

public class Offer{
    private int id;
    private int applicationId;
    private int ctc;
    private Date joiningDate;
    private Date deadlineToAccept;
    private String notes;

    public Offer(){}

    public Offer(int applicationId, int ctc, Date joiningDate, Date deadlineToAccept, String notes){
        this.applicationId = applicationId;
        this.ctc = ctc;
        this.joiningDate = joiningDate;
        this.deadlineToAccept = deadlineToAccept;
        this.notes = notes;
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

    public int getCtc() {
        return ctc;
    }

    public void setCtc(int ctc) {
        this.ctc = ctc;
    }

    public Date getJoiningDate() {
        return joiningDate;
    }

    public void setJoiningDate(Date joiningDate) {
        this.joiningDate = joiningDate;
    }

    public Date getDeadlineToAccept() {
        return deadlineToAccept;
    }

    public void setDeadlineToAccept(Date deadlineToAccept) {
        this.deadlineToAccept = deadlineToAccept;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}
