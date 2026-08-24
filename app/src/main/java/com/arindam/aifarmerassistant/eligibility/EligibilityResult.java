package com.arindam.aifarmerassistant.eligibility;

public class EligibilityResult {

    private String schemeName;
    private boolean eligible;
    private String reason;

    public EligibilityResult(String schemeName,
                             boolean eligible,
                             String reason) {

        this.schemeName = schemeName;
        this.eligible = eligible;
        this.reason = reason;
    }

    public String getSchemeName() {
        return schemeName;
    }

    public boolean isEligible() {
        return eligible;
    }

    public String getReason() {
        return reason;
    }
}