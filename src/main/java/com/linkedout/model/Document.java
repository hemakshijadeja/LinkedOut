package com.linkedout.model;

public class Document{
    private int id;
    private int applicationId;
    private String resumeVersion;
    private String coverLetter;

    public Document(){}

    public Document(int applicationId, String resumeVersion, String coverLetter){
        this.applicationId = applicationId;
        this.resumeVersion = resumeVersion;
        this.coverLetter = coverLetter;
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

    public String getResumeVersion() {
        return resumeVersion;
    }

    public void setResumeVersion(String resumeVersion) {
        this.resumeVersion = resumeVersion;
    }

    public String getCoverLetter() {
        return coverLetter;
    }

    public void setCoverLetter(String coverLetter) {
        this.coverLetter = coverLetter;
    }
}
