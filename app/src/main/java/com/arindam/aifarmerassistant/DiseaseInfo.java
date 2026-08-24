package com.arindam.aifarmerassistant;

public class DiseaseInfo {

    private final String diseaseName;
    private final String treatment;
    private final String prevention;

    public DiseaseInfo(String diseaseName,
                       String treatment,
                       String prevention) {

        this.diseaseName = diseaseName;
        this.treatment = treatment;
        this.prevention = prevention;
    }

    public String getDiseaseName() {
        return diseaseName;
    }

    public String getTreatment() {
        return treatment;
    }

    public String getPrevention() {
        return prevention;
    }
}