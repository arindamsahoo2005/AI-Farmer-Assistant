package com.arindam.aifarmerassistant.schemes;

public class GovernmentScheme {

    private String name;
    private String benefit;
    private String eligibility;
    private String documents;
    private String applyLink;
    private String details;
    private String category;
    private String state;
    private String status;
    private String lastUpdated;

    public GovernmentScheme(
            String name,
            String benefit,
            String eligibility,
            String documents,
            String applyLink,
            String details,
            String category,
            String state,
            String status,
            String lastUpdated) {

        this.name = name;
        this.benefit = benefit;
        this.eligibility = eligibility;
        this.documents = documents;
        this.applyLink = applyLink;
        this.details = details;
        this.category = category;
        this.state = state;
        this.status = status;
        this.lastUpdated = lastUpdated;
    }

    public String getName() {
        return name;
    }

    public String getBenefit() {
        return benefit;
    }

    public String getEligibility() {
        return eligibility;
    }

    public String getDocuments() {
        return documents;
    }

    public String getApplyLink() {
        return applyLink;
    }

    public String getDetails() {
        return details;
    }

    public String getCategory() {
        return category;
    }

    public String getState() {
        return state;
    }

    public String getStatus() {
        return status;
    }

    public String getLastUpdated() {
        return lastUpdated;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setBenefit(String benefit) {
        this.benefit = benefit;
    }

    public void setEligibility(String eligibility) {
        this.eligibility = eligibility;
    }

    public void setDocuments(String documents) {
        this.documents = documents;
    }

    public void setApplyLink(String applyLink) {
        this.applyLink = applyLink;
    }

    public void setDetails(String details) {
        this.details = details;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setState(String state) {
        this.state = state;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setLastUpdated(String lastUpdated) {
        this.lastUpdated = lastUpdated;
    }
}