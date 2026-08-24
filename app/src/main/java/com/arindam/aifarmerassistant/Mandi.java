package com.arindam.aifarmerassistant;

public class Mandi {

    private String mandiId;
    private String mandiName;
    private String state;
    private String district;
    private String address;

    private double latitude;
    private double longitude;
    private double distanceKm;

    private double cropPrice;
    private double transportCost;
    private double netProfit;

    private String phoneNumber;

    private boolean favourite;

    public Mandi() {
    }

    public Mandi(
            String mandiId,
            String mandiName,
            String state,
            String district,
            String address,
            double latitude,
            double longitude,
            double cropPrice,
            double transportCost,
            String phoneNumber
    ) {
        this.mandiId = mandiId;
        this.mandiName = mandiName;
        this.state = state;
        this.district = district;
        this.address = address;
        this.latitude = latitude;
        this.longitude = longitude;

        this.cropPrice = cropPrice;
        this.transportCost = transportCost;
        this.phoneNumber = phoneNumber;

        this.netProfit = cropPrice - transportCost;
    }

    public String getMandiId() {
        return mandiId;
    }

    public void setMandiId(String mandiId) {
        this.mandiId = mandiId;
    }

    public String getMandiName() {
        return mandiName;
    }

    public void setMandiName(String mandiName) {
        this.mandiName = mandiName;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    public double getDistanceKm() {
        return distanceKm;
    }

    public void setDistanceKm(double distanceKm) {
        this.distanceKm = distanceKm;
    }

    public double getCropPrice() {
        return cropPrice;
    }

    public void setCropPrice(double cropPrice) {
        this.cropPrice = cropPrice;
        calculateProfit();
    }

    public double getTransportCost() {
        return transportCost;
    }

    public void setTransportCost(double transportCost) {
        this.transportCost = transportCost;
        calculateProfit();
    }

    public double getNetProfit() {
        return netProfit;
    }

    public void setNetProfit(double netProfit) {
        this.netProfit = netProfit;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public boolean isFavourite() {
        return favourite;
    }

    public void setFavourite(boolean favourite) {
        this.favourite = favourite;
    }

    private void calculateProfit() {
        netProfit = cropPrice - transportCost;
    }
}