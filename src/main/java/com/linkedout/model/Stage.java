package com.linkedout.model;

import java.sql.Date;

public class Stage {
    public enum Type{OA, technical, HR, managerial}
    public enum Outcome{cleared, rejected, pending}

    private int id;
    private int applicationId;
    private Type type;
    private Date scheduledDate;
    private Outcome outcome;
    private String feedbackNotes;

    public Stage(){}

    public Stage(int applicationId, Type type, Date scheduledDate, Outcome outcome, String feedbackNotes){
        this.applicationId = applicationId;
        this.type = type;
        this.scheduledDate = scheduledDate;
        this.outcome = outcome;
        this.feedbackNotes = feedbackNotes;
    }
    public Stage(int applicationId, Type type, Date scheduledDate, String feedbackNotes){
        this.applicationId = applicationId;
        this.type = type;
        this.scheduledDate = scheduledDate;
        this.outcome = Outcome.pending;
        this.feedbackNotes = feedbackNotes;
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

    public Type getType() {
        return type;
    }

    public void setType(Type type) {
        this.type = type;
    }

    public Date getScheduledDate() {
        return scheduledDate;
    }

    public void setScheduledDate(Date scheduledDate) {
        this.scheduledDate = scheduledDate;
    }

    public Outcome getOutcome() {
        return outcome;
    }

    public void setOutcome(Outcome outcome) {
        this.outcome = outcome;
    }

    public String getFeedbackNotes() {
        return feedbackNotes;
    }

    public void setFeedbackNotes(String feedbackNotes) {
        this.feedbackNotes = feedbackNotes;
    }

    public void setId(int id){this.id = id;}
}
