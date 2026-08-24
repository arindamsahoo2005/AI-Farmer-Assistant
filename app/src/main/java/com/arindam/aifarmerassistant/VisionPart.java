package com.arindam.aifarmerassistant;

import com.google.gson.annotations.SerializedName;

public class VisionPart {

    @SerializedName("text")
    private String text;

    @SerializedName("inline_data")
    private InlineData inlineData;

    public VisionPart(String text) {
        this.text = text;
    }

    public VisionPart(InlineData inlineData) {
        this.inlineData = inlineData;
    }

    public String getText() {
        return text;
    }

    public InlineData getInlineData() {
        return inlineData;
    }
}