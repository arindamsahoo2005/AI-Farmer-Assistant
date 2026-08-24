package com.arindam.aifarmerassistant.farm;

public class FarmModel {

    private String id;
    private String farmName;
    private String crop;
    private String area;
    private String soil;
    private String irrigation;
    private double latitude;
    private double longitude;
    private String imageUrl;

    // Required empty constructor for Firestore
    public FarmModel() {
    }

    public FarmModel(String id,
                     String farmName,
                     String crop,
                     String area,
                     String soil,
                     String irrigation,
                     double latitude,
                     double longitude,
                     String imageUrl) {

        this.id = id;
        this.farmName = farmName;
        this.crop = crop;
        this.area = area;
        this.soil = soil;
        this.irrigation = irrigation;
        this.latitude = latitude;
        this.longitude = longitude;
        this.imageUrl = imageUrl;
    }

    // -----------------------------
    // ID
    // -----------------------------
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    // -----------------------------
    // Farm Name
    // -----------------------------
    public String getFarmName() {
        return farmName;
    }

    public void setFarmName(String farmName) {
        this.farmName = farmName;
    }

    // -----------------------------
    // Crop
    // -----------------------------
    public String getCrop() {
        return crop;
    }

    public void setCrop(String crop) {
        this.crop = crop;
    }

    // -----------------------------
    // Area
    // -----------------------------
    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    // -----------------------------
    // Soil
    // -----------------------------
    public String getSoil() {
        return soil;
    }

    public void setSoil(String soil) {
        this.soil = soil;
    }

    // -----------------------------
    // Irrigation
    // -----------------------------
    public String getIrrigation() {
        return irrigation;
    }

    public void setIrrigation(String irrigation) {
        this.irrigation = irrigation;
    }

    // -----------------------------
    // Latitude
    // -----------------------------
    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    // -----------------------------
    // Longitude
    // -----------------------------
    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    // -----------------------------
    // Image URL
    // -----------------------------
    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }
}