package com.arindam.aifarmerassistant.fertilizer;

public class FertilizerResult {

    private Fertilizer fertilizer;

    public FertilizerResult(Fertilizer fertilizer) {
        this.fertilizer = fertilizer;
    }

    public Fertilizer getFertilizer() {
        return fertilizer;
    }

    public void setFertilizer(Fertilizer fertilizer) {
        this.fertilizer = fertilizer;
    }
}