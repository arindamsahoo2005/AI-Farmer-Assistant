package com.arindam.aifarmerassistant;

import java.util.List;

public class VisionRequest {

    private List<VisionContent> contents;
    private GenerationConfig generationConfig;

    public VisionRequest(List<VisionContent> contents) {
        this.contents = contents;
    }

    public List<VisionContent> getContents() {
        return contents;
    }

    public void setContents(List<VisionContent> contents) {
        this.contents = contents;
    }

    public GenerationConfig getGenerationConfig() {
        return generationConfig;
    }

    public void setGenerationConfig(GenerationConfig generationConfig) {
        this.generationConfig = generationConfig;
    }

    /**
     * Gemini 3.7 Flash generation controls. The model defaults to medium
     * thinking; disease-image classification is latency-sensitive, so use
     * the documented low thinking level.
     */
    public static class GenerationConfig {
        private final int maxOutputTokens;
        private final ThinkingConfig thinkingConfig;

        public GenerationConfig(int maxOutputTokens, String thinkingLevel) {
            this.maxOutputTokens = maxOutputTokens;
            this.thinkingConfig = new ThinkingConfig(thinkingLevel);
        }

        public int getMaxOutputTokens() {
            return maxOutputTokens;
        }

        public ThinkingConfig getThinkingConfig() {
            return thinkingConfig;
        }
    }

    public static class ThinkingConfig {
        private final String thinkingLevel;

        public ThinkingConfig(String thinkingLevel) {
            this.thinkingLevel = thinkingLevel;
        }

        public String getThinkingLevel() {
            return thinkingLevel;
        }
    }
}
