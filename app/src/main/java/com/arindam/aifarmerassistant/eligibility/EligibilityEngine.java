package com.arindam.aifarmerassistant.eligibility;

import java.util.ArrayList;
import java.util.List;

public class EligibilityEngine {

    public List<EligibilityResult> checkEligibility(FarmerProfile farmer) {

        List<EligibilityResult> results = new ArrayList<>();

        if (farmer.hasAadhaar() && farmer.hasBankAccount()) {

            results.add(new EligibilityResult(
                    "PM-KISAN",
                    true,
                    "Eligible because Aadhaar and Bank Account are available."
            ));

            results.add(new EligibilityResult(
                    "PM Fasal Bima Yojana",
                    true,
                    "Eligible for crop insurance."
            ));

        } else {

            results.add(new EligibilityResult(
                    "PM-KISAN",
                    false,
                    "Aadhaar and Bank Account are required."
            ));

            results.add(new EligibilityResult(
                    "PM Fasal Bima Yojana",
                    false,
                    "Documents are incomplete."
            ));
        }

        if (farmer.getState().equalsIgnoreCase("West Bengal")) {

            results.add(new EligibilityResult(
                    "Krishak Bandhu",
                    true,
                    "Available for West Bengal farmers."
            ));
        }

        if (farmer.getState().equalsIgnoreCase("Odisha")) {

            results.add(new EligibilityResult(
                    "KALIA Scheme",
                    true,
                    "Available for Odisha farmers."
            ));
        }

        return results;
    }
}