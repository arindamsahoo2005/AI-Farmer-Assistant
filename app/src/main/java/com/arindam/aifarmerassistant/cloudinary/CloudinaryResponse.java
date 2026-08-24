package com.arindam.aifarmerassistant.cloudinary;

import com.google.gson.annotations.SerializedName;

public class CloudinaryResponse {

    @SerializedName("secure_url")
    private String secureUrl;

    public String getSecureUrl() {
        return secureUrl;
    }

    public void setSecureUrl(String secureUrl) {
        this.secureUrl = secureUrl;
    }
}