package com.arindam.aifarmerassistant.fertilizer;

public class FertilizerCalculator {

    public double calculateCost(double pricePerAcre,
                                double areaInAcres) {

        return pricePerAcre * areaInAcres;
    }
}