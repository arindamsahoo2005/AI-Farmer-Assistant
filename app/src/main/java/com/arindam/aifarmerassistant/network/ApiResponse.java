package com.arindam.aifarmerassistant.network;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class ApiResponse {

    @SerializedName("records")
    private List<MandiResponse> records;

    public List<MandiResponse> getRecords() {
        return records;
    }

    public void setRecords(List<MandiResponse> records) {
        this.records = records;
    }
}