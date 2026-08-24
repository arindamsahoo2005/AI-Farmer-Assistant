package com.arindam.aifarmerassistant.eligibility;

public class RecommendationEngine {

    public AIRecommendation generate(FarmerProfile farmer) {

        int score = 0;

        if (farmer.hasAadhaar())
            score += 20;

        if (farmer.hasBankAccount())
            score += 20;

        if (farmer.getLandType().equalsIgnoreCase("Owned"))
            score += 20;

        if (farmer.getFarmSize().equalsIgnoreCase("<2 Acres"))
            score += 15;

        if (farmer.getAnnualIncome().equalsIgnoreCase("<1 Lakh"))
            score += 15;

        if (farmer.getState().equalsIgnoreCase("West Bengal"))
            score += 10;

        String level;

        if (score >= 90)
            level = "★★★★★ Excellent";

        else if (score >= 75)
            level = "★★★★ Very Good";

        else if (score >= 60)
            level = "★★★ Good";

        else if (score >= 40)
            level = "★★ Fair";

        else
            level = "★ Low";

        String recommendation;

        if (score >= 90)
            recommendation = "Apply immediately for all eligible schemes.";

        else if (score >= 75)
            recommendation = "You are eligible for most government schemes.";

        else if (score >= 60)
            recommendation = "Complete missing documents to increase eligibility.";

        else
            recommendation = "Update Aadhaar, bank details and land records first.";

        return new AIRecommendation(
                score,
                level,
                recommendation
        );
    }
}