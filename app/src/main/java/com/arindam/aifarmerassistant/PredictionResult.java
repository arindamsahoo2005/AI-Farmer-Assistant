package com.arindam.aifarmerassistant;

public class PredictionResult {

    private final String diseaseName;
    private final float confidence;

    public PredictionResult(String diseaseName, float confidence) {
        this.diseaseName = diseaseName;
        this.confidence = confidence;
    }

    public String getDiseaseName() {
        return diseaseName;
    }

    public float getConfidence() {
        return confidence;
    }
}