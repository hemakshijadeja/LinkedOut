package com.linkedout.model;

import java.sql.Date;
import java.sql.Time;
import java.sql.Timestamp;

public class Application {
    public enum Source{LinkedIn, referral, campus, direct, other}
    public enum CurrentStatus{applied, inProgress, rejected, offerReceived, withdrawn}

    private int id;
    private int roleId;
    private Date dateApplied;
    private Source source;
    private CurrentStatus currentStatus;
    private Timestamp lastUpdated;

    public Application(){}

    public Application(int roleId, Date dateApplied, Source source, CurrentStatus currentStatus){
        this.roleId = roleId;
        this.dateApplied = dateApplied;
        this.source = source;
        this.currentStatus = currentStatus;
    }

    public Application(int roleId, Date dateApplied, Source source){
        this.roleId = roleId;
        this.dateApplied = dateApplied;
        this.source = source;
        this.currentStatus = CurrentStatus.applied;
    }

    public int getId() {
        return id;
    }

    public int getRoleId() {
        return roleId;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setRoleId(int roleId) {
        this.roleId = roleId;
    }

    public Date getDateApplied() {
        return dateApplied;
    }

    public void setDateApplied(Date dateApplied) {
        this.dateApplied = dateApplied;
    }

    public Source getSource() {
        return source;
    }

    public void setSource(Source source) {
        this.source = source;
    }

    public CurrentStatus getCurrentStatus() {
        return currentStatus;
    }

    public void setCurrentStatus(CurrentStatus currentStatus) {
        this.currentStatus = currentStatus;
    }
    public void setLastUpdated(Timestamp lastUpdated) {this.lastUpdated = lastUpdated;}
}
