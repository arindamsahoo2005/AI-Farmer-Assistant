package com.arindam.aifarmerassistant.eligibility;

public class AIRecommendation {

    private int score;
    private String level;
    private String recommendation;

    public AIRecommendation(int score,
                            String level,
                            String recommendation) {

        this.score = score;
        this.level = level;
        this.recommendation = recommendation;
    }

    public int getScore() {
        return score;
    }

    public String getLevel() {
        return level;
    }

    public String getRecommendation() {
        return recommendation;
    }
}