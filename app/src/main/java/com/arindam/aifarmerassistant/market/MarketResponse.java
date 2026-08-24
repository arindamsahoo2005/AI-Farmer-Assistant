package com.arindam.aifarmerassistant.market;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class MarketResponse {

    @SerializedName("records")
    private List<MarketItem> records;

    public List<MarketItem> getRecords() {
        return records;
    }

    public void setRecords(List<MarketItem> records) {
        this.records = records;
    }
}