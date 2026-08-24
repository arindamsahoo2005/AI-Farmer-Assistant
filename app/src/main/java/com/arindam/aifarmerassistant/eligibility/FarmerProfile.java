package com.arindam.aifarmerassistant.eligibility;

public class FarmerProfile {

    private String state;
    private String landType;
    private String farmSize;
    private String cropType;
    private String annualIncome;
    private boolean hasAadhaar;
    private boolean hasBankAccount;

    public FarmerProfile(String state,
                         String landType,
                         String farmSize,
                         String cropType,
                         String annualIncome,
                         boolean hasAadhaar,
                         boolean hasBankAccount) {

        this.state = state;
        this.landType = landType;
        this.farmSize = farmSize;
        this.cropType = cropType;
        this.annualIncome = annualIncome;
        this.hasAadhaar = hasAadhaar;
        this.hasBankAccount = hasBankAccount;
    }

    public String getState() {
        return state;
    }

    public String getLandType() {
        return landType;
    }

    public String getFarmSize() {
        return farmSize;
    }

    public String getCropType() {
        return cropType;
    }

    public String getAnnualIncome() {
        return annualIncome;
    }

    public boolean hasAadhaar() {
        return hasAadhaar;
    }

    public boolean hasBankAccount() {
        return hasBankAccount;
    }
}