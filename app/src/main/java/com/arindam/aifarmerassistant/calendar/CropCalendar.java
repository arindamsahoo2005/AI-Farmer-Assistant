package com.arindam.aifarmerassistant.calendar;

public class CropCalendar {

    private String crop;
    private String month;
    private String stage;
    private String irrigation;
    private String fertilizer;
    private String pestAlert;
    private String harvest;
    private String tip;

    public CropCalendar(String crop,
                        String month,
                        String stage,
                        String irrigation,
                        String fertilizer,
                        String pestAlert,
                        String harvest,
                        String tip) {

        this.crop = crop;
        this.month = month;
        this.stage = stage;
        this.irrigation = irrigation;
        this.fertilizer = fertilizer;
        this.pestAlert = pestAlert;
        this.harvest = harvest;
        this.tip = tip;
    }

    public String getCrop() {
        return crop;
    }

    public String getMonth() {
        return month;
    }

    public String getStage() {
        return stage;
    }

    public String getIrrigation() {
        return irrigation;
    }

    public String getFertilizer() {
        return fertilizer;
    }

    public String getPestAlert() {
        return pestAlert;
    }

    public String getHarvest() {
        return harvest;
    }

    public String getTip() {
        return tip;
    }
}