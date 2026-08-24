package com.arindam.aifarmerassistant;

import com.google.gson.annotations.SerializedName;

public class InlineData {

    @SerializedName("mime_type")
    private String mimeType;

    @SerializedName("data")
    private String data;

    public InlineData(String mimeType, String data) {
        this.mimeType = mimeType;
        this.data = data;
    }

    public String getMimeType() {
        return mimeType;
    }

    public String getData() {
        return data;
    }
}