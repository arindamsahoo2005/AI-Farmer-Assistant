package com.arindam.aifarmerassistant.fertilizer;

public class Fertilizer {

    private String cropName;
    private String growthStage;
    private String diseaseName;

    private String fertilizerName;
    private String dosage;

    private String organicAlternative;

    private String precautions;

    private String applicationMethod;

    private double estimatedCost;

    public Fertilizer() {
    }

    public Fertilizer(String cropName,
                      String growthStage,
                      String diseaseName,
                      String fertilizerName,
                      String dosage,
                      String organicAlternative,
                      String precautions,
                      String applicationMethod,
                      double estimatedCost) {

        this.cropName = cropName;
        this.growthStage = growthStage;
        this.diseaseName = diseaseName;
        this.fertilizerName = fertilizerName;
        this.dosage = dosage;
        this.organicAlternative = organicAlternative;
        this.precautions = precautions;
        this.applicationMethod = applicationMethod;
        this.estimatedCost = estimatedCost;
    }

    public String getCropName() {
        return cropName;
    }

    public void setCropName(String cropName) {
        this.cropName = cropName;
    }

    public String getGrowthStage() {
        return growthStage;
    }

    public void setGrowthStage(String growthStage) {
        this.growthStage = growthStage;
    }

    public String getDiseaseName() {
        return diseaseName;
    }

    public void setDiseaseName(String diseaseName) {
        this.diseaseName = diseaseName;
    }

    public String getFertilizerName() {
        return fertilizerName;
    }

    public void setFertilizerName(String fertilizerName) {
        this.fertilizerName = fertilizerName;
    }

    public String getDosage() {
        return dosage;
    }

    public void setDosage(String dosage) {
        this.dosage = dosage;
    }

    public String getOrganicAlternative() {
        return organicAlternative;
    }

    public void setOrganicAlternative(String organicAlternative) {
        this.organicAlternative = organicAlternative;
    }

    public String getPrecautions() {
        return precautions;
    }

    public void setPrecautions(String precautions) {
        this.precautions = precautions;
    }

    public String getApplicationMethod() {
        return applicationMethod;
    }

    public void setApplicationMethod(String applicationMethod) {
        this.applicationMethod = applicationMethod;
    }

    public double getEstimatedCost() {
        return estimatedCost;
    }

    public void setEstimatedCost(double estimatedCost) {
        this.estimatedCost = estimatedCost;
    }
}