package com.arindam.aifarmerassistant.network;

import com.google.gson.annotations.SerializedName;

public class MandiResponse {

    @SerializedName("state")
    private String state;

    @SerializedName("district")
    private String district;

    @SerializedName("market")
    private String market;

    @SerializedName("commodity")
    private String commodity;

    @SerializedName("variety")
    private String variety;

    @SerializedName("grade")
    private String grade;

    @SerializedName("arrival_date")
    private String arrivalDate;

    @SerializedName("min_price")
    private String minPrice;

    @SerializedName("max_price")
    private String maxPrice;

    @SerializedName("modal_price")
    private String modalPrice;

    public String getState() {
        return state;
    }

    public String getDistrict() {
        return district;
    }

    public String getMarket() {
        return market;
    }

    public String getCommodity() {
        return commodity;
    }

    public String getVariety() {
        return variety;
    }

    public String getGrade() {
        return grade;
    }

    public String getArrivalDate() {
        return arrivalDate;
    }

    public String getMinPrice() {
        return minPrice;
    }

    public String getMaxPrice() {
        return maxPrice;
    }

    public String getModalPrice() {
        return modalPrice;
    }

    public double getModalPriceAsDouble() {
        try {
            return Double.parseDouble(modalPrice);
        } catch (Exception e) {
            return 0;
        }
    }
}