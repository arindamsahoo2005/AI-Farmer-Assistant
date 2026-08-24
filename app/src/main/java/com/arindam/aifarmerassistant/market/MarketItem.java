package com.arindam.aifarmerassistant.market;

import com.google.gson.annotations.SerializedName;

public class MarketItem {

    @SerializedName("commodity")
    private String commodity;

    @SerializedName("market")
    private String market;

    @SerializedName("state")
    private String state;

    @SerializedName("district")
    private String district;

    @SerializedName("min_price")
    private String minPrice;

    @SerializedName("max_price")
    private String maxPrice;

    @SerializedName("modal_price")
    private String modalPrice;

    @SerializedName("arrival_date")
    private String arrivalDate;

    public String getCommodity() {
        return commodity;
    }

    public String getMarket() {
        return market;
    }

    public String getState() {
        return state;
    }

    public String getDistrict() {
        return district;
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

    public String getArrivalDate() {
        return arrivalDate;
    }
}