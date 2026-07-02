package com.linkedout.model;

public class Role {
    public enum RoleType {SDE, Data, DevOps, Other}
    public enum WorkMode {remote, hybrid, onsite}

    private int id;
    private int companyId;
    private String jobTitle;
    private RoleType roleType;
    private WorkMode workMode;
    private int ctcMin;
    private int ctcMax;

    public Role(){}

    public Role(int companyId, String jobTitle, RoleType roleType, WorkMode workMode, int ctcMin, int ctcMax) {
        this.companyId = companyId;
        this.jobTitle = jobTitle;
        this.roleType = roleType;
        this.workMode = workMode;
        this.ctcMin = ctcMin;
        this.ctcMax = ctcMax;
    }

    public int getId() {
        return id;
    }

    public int getCompanyId() {
        return companyId;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public RoleType getRoleType() {
        return roleType;
    }

    public WorkMode getWorkMode() {
        return workMode;
    }

    public int getCtcMin() {
        return ctcMin;
    }

    public int getCtcMax() {
        return ctcMax;
    }

    public void setCompanyId(int companyId) {
        this.companyId = companyId;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public void setRoleType(RoleType roleType) {
        this.roleType = roleType;
    }

    public void setWorkMode(WorkMode workMode) {
        this.workMode = workMode;
    }

    public void setCtcMin(int ctcMin) {
        this.ctcMin = ctcMin;
    }

    public void setCtcMax(int ctcMax) {
        this.ctcMax = ctcMax;
    }

    public void setId(int id){this.id = id;}
}
