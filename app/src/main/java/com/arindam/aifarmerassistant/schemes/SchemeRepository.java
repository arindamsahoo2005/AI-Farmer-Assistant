package com.arindam.aifarmerassistant.schemes;

import java.util.ArrayList;
import java.util.List;

public class SchemeRepository {

    public List<GovernmentScheme> getSchemes() {

        List<GovernmentScheme> list = new ArrayList<>();

        // 1 PM-KISAN
        list.add(new GovernmentScheme(
                "PM-KISAN",
                "₹6,000 financial assistance per year.",
                "Landholding farmer families.",
                "Aadhaar Card\nLand Record\nBank Passbook\nMobile Number",
                "https://pmkisan.gov.in/",
                "Provides direct income support to eligible farmers.",
                "Income Support",
                "Central Government",
                "Active",
                "2026"
        ));

        // 2 PM Fasal Bima Yojana
        list.add(new GovernmentScheme(
                "PM Fasal Bima Yojana",
                "Crop insurance against natural calamities.",
                "Farmers cultivating notified crops.",
                "Aadhaar\nBank Account\nLand Record",
                "https://pmfby.gov.in/",
                "Insurance protection against crop loss.",
                "Crop Insurance",
                "Central Government",
                "Active",
                "2026"
        ));

        // 3 Kisan Credit Card
        list.add(new GovernmentScheme(
                "Kisan Credit Card",
                "Low interest agricultural loan.",
                "Eligible farmers.",
                "Aadhaar\nPAN\nLand Record",
                "https://services.india.gov.in/",
                "Provides agricultural credit.",
                "Agricultural Credit",
                "Central Government",
                "Active",
                "2026"
        ));

        // 4 Soil Health Card
        list.add(new GovernmentScheme(
                "Soil Health Card",
                "Free soil testing.",
                "All farmers.",
                "Aadhaar\nLand Details",
                "https://soilhealth.dac.gov.in/",
                "Improves soil fertility.",
                "Soil Health",
                "Central Government",
                "Active",
                "2026"
        ));

        // 5 PMKSY
        list.add(new GovernmentScheme(
                "PM Krishi Sinchayee Yojana",
                "Support for irrigation.",
                "Eligible farmers.",
                "Aadhaar\nLand Record",
                "https://pmksy.gov.in/",
                "Improves irrigation facilities.",
                "Irrigation",
                "Central Government",
                "Active",
                "2026"
        ));

        // 6 e-NAM
        list.add(new GovernmentScheme(
                "e-NAM",
                "National online agriculture market.",
                "Farmers and traders.",
                "Aadhaar\nBank Account",
                "https://www.enam.gov.in/",
                "Sell produce digitally.",
                "Marketing",
                "Central Government",
                "Active",
                "2026"
        ));

        // 7 Agriculture Infrastructure Fund
        list.add(new GovernmentScheme(
                "Agriculture Infrastructure Fund",
                "Financial support for infrastructure.",
                "Farmers, PACS, FPOs.",
                "Aadhaar\nProject Details",
                "https://agriinfra.dac.gov.in/",
                "Warehouse and storage support.",
                "Infrastructure",
                "Central Government",
                "Active",
                "2026"
        ));

        // 8 PKVY
        list.add(new GovernmentScheme(
                "Paramparagat Krishi Vikas Yojana",
                "Organic farming support.",
                "Interested farmers.",
                "Aadhaar\nLand Record",
                "https://pgsindia-ncof.gov.in/",
                "Promotes organic farming.",
                "Organic Farming",
                "Central Government",
                "Active",
                "2026"
        ));

        // 9 National Food Security Mission
        list.add(new GovernmentScheme(
                "National Food Security Mission",
                "Increase food grain production.",
                "Eligible farmers.",
                "Aadhaar\nLand Details",
                "https://nfsm.gov.in/",
                "Support for cereals and pulses.",
                "Food Security",
                "Central Government",
                "Active",
                "2026"
        ));

        // 10 MIDH
        list.add(new GovernmentScheme(
                "Mission for Integrated Development of Horticulture",
                "Financial assistance for horticulture.",
                "Horticulture farmers.",
                "Land Record\nAadhaar",
                "https://midh.gov.in/",
                "Support for fruits and vegetables.",
                "Horticulture",
                "Central Government",
                "Active",
                "2026"
        ));
        // 11. Sub-Mission on Agricultural Mechanization (SMAM)
        list.add(new GovernmentScheme(
                "Sub-Mission on Agricultural Mechanization (SMAM)",
                "Subsidy on tractors, harvesters and farm machinery.",
                "Eligible farmers and Farmer Producer Organizations (FPOs).",
                "Aadhaar\nLand Record\nBank Account",
                "https://agrimachinery.nic.in/",
                "Promotes agricultural mechanization and modern farming equipment.",
                "Farm Mechanization",
                "Central Government",
                "Active",
                "2026"
        ));

        // 12. Rashtriya Krishi Vikas Yojana (RKVY)
        list.add(new GovernmentScheme(
                "Rashtriya Krishi Vikas Yojana (RKVY)",
                "Financial assistance for agriculture development projects.",
                "Farmers and agriculture organizations.",
                "Aadhaar\nProject Proposal\nBank Details",
                "https://rkvy.nic.in/",
                "Supports state agricultural development projects.",
                "Agriculture Development",
                "Central Government",
                "Active",
                "2026"
        ));

        // 13. PM-KUSUM
        list.add(new GovernmentScheme(
                "PM-KUSUM",
                "Subsidy for solar pumps and solar power plants.",
                "Eligible farmers and farmer groups.",
                "Aadhaar\nLand Record\nBank Details",
                "https://pmkusum.mnre.gov.in/",
                "Promotes renewable energy in agriculture.",
                "Solar Agriculture",
                "Central Government",
                "Active",
                "2026"
        ));

        // 14. National Livestock Mission
        list.add(new GovernmentScheme(
                "National Livestock Mission",
                "Financial support for livestock farming.",
                "Livestock farmers.",
                "Aadhaar\nBank Account",
                "https://nlm.udyamimitra.in/",
                "Supports dairy, poultry, sheep and goat farming.",
                "Livestock",
                "Central Government",
                "Active",
                "2026"
        ));

        // 15. Pradhan Mantri Matsya Sampada Yojana
        list.add(new GovernmentScheme(
                "Pradhan Mantri Matsya Sampada Yojana",
                "Support for fisheries and aquaculture.",
                "Fish farmers and fisheries entrepreneurs.",
                "Aadhaar\nBank Account\nProject Details",
                "https://pmmsy.dof.gov.in/",
                "Boosts fisheries production and infrastructure.",
                "Fisheries",
                "Central Government",
                "Active",
                "2026"
        ));

        // 16. Digital Agriculture Mission
        list.add(new GovernmentScheme(
                "Digital Agriculture Mission",
                "Digital services for farmers.",
                "All eligible farmers.",
                "Aadhaar\nMobile Number",
                "https://agriwelfare.gov.in/",
                "Promotes digital agriculture services.",
                "Digital Agriculture",
                "Central Government",
                "Active",
                "2026"
        ));

        // 17. AgriStack
        list.add(new GovernmentScheme(
                "AgriStack",
                "Digital farmer identity and agriculture services.",
                "Registered farmers.",
                "Aadhaar\nLand Record",
                "https://agriwelfare.gov.in/",
                "Integrated digital agriculture ecosystem.",
                "Digital Services",
                "Central Government",
                "Active",
                "2026"
        ));

        // 18. Farmer Producer Organization (FPO)
        list.add(new GovernmentScheme(
                "Farmer Producer Organization (FPO)",
                "Financial and technical support for FPOs.",
                "Registered Farmer Producer Organizations.",
                "Registration Certificate\nBank Details",
                "https://sfacindia.com/",
                "Strengthens farmer collectives and market access.",
                "Farmer Organizations",
                "Central Government",
                "Active",
                "2026"
        ));

        // 19. Weather Based Crop Insurance Scheme
        list.add(new GovernmentScheme(
                "Weather Based Crop Insurance Scheme",
                "Insurance against adverse weather conditions.",
                "Eligible farmers cultivating notified crops.",
                "Aadhaar\nLand Record\nBank Account",
                "https://pmfby.gov.in/",
                "Protects farmers from weather-related crop losses.",
                "Crop Insurance",
                "Central Government",
                "Active",
                "2026"
        ));

        // 20. Kisan Call Center
        list.add(new GovernmentScheme(
                "Kisan Call Center",
                "Free agricultural advice from experts.",
                "All farmers.",
                "Mobile Number",
                "https://mkisan.gov.in/",
                "24×7 agricultural guidance from agricultural experts.",
                "Farmer Support",
                "Central Government",
                "Active",
                "2026"
        ));
        // 21. Krishak Bandhu (West Bengal)
        list.add(new GovernmentScheme(
                "Krishak Bandhu",
                "Financial assistance and life insurance for farmers.",
                "Eligible farmers of West Bengal.",
                "Aadhaar\nLand Record\nBank Account",
                "https://krishakbandhu.net/",
                "Provides financial support and death benefit for farming families.",
                "Income Support",
                "West Bengal",
                "Active",
                "2026"
        ));

        // 22. Bangla Shasya Bima
        list.add(new GovernmentScheme(
                "Bangla Shasya Bima",
                "State-funded crop insurance.",
                "Farmers of West Bengal.",
                "Aadhaar\nLand Record\nBank Account",
                "https://banglashasyabima.net/",
                "Protects crops against natural calamities.",
                "Crop Insurance",
                "West Bengal",
                "Active",
                "2026"
        ));

        // 23. KALIA Scheme (Odisha)
        list.add(new GovernmentScheme(
                "KALIA Scheme",
                "Financial assistance for small and marginal farmers.",
                "Eligible farmers of Odisha.",
                "Aadhaar\nBank Account",
                "https://kalia.odisha.gov.in/",
                "Supports cultivation, livelihoods and vulnerable farmers.",
                "Income Support",
                "Odisha",
                "Active",
                "2026"
        ));

        // 24. Mukhyamantri Krishi Ashirwad Yojana (Jharkhand)
        list.add(new GovernmentScheme(
                "Mukhyamantri Krishi Ashirwad Yojana",
                "Income support before cultivation.",
                "Eligible farmers of Jharkhand.",
                "Aadhaar\nLand Record",
                "https://mmkay.jharkhand.gov.in/",
                "Provides seasonal financial assistance.",
                "Income Support",
                "Jharkhand",
                "Active",
                "2026"
        ));

        // 25. Bihar Krishi Input Anudan
        list.add(new GovernmentScheme(
                "Bihar Krishi Input Anudan",
                "Compensation for crop damage.",
                "Eligible farmers of Bihar.",
                "Aadhaar\nLand Record\nBank Account",
                "https://dbtagriculture.bihar.gov.in/",
                "Provides relief after crop loss.",
                "Crop Assistance",
                "Bihar",
                "Active",
                "2026"
        ));

        // 26. Assam Agriculture Support Scheme
        list.add(new GovernmentScheme(
                "Assam Agriculture Support Scheme",
                "Financial support for agriculture.",
                "Eligible farmers of Assam.",
                "Aadhaar\nBank Account",
                "https://agri-horti.assam.gov.in/",
                "Supports agricultural development in Assam.",
                "Agriculture Development",
                "Assam",
                "Active",
                "2026"
        ));

        // 27. YSR Rythu Bharosa (Andhra Pradesh)
        list.add(new GovernmentScheme(
                "YSR Rythu Bharosa",
                "Investment support for farmers.",
                "Eligible farmers of Andhra Pradesh.",
                "Aadhaar\nLand Record\nBank Account",
                "https://ysrrythubharosa.ap.gov.in/",
                "Financial assistance for farming families.",
                "Income Support",
                "Andhra Pradesh",
                "Active",
                "2026"
        ));

        // 28. Rythu Bandhu (Telangana)
        list.add(new GovernmentScheme(
                "Rythu Bandhu",
                "Investment support every crop season.",
                "Eligible farmers of Telangana.",
                "Aadhaar\nLand Record",
                "https://rythubandhu.telangana.gov.in/",
                "Supports agricultural investment before cultivation.",
                "Income Support",
                "Telangana",
                "Active",
                "2026"
        ));

        // 29. Raitha Siri (Karnataka)
        list.add(new GovernmentScheme(
                "Raitha Siri",
                "Support for sustainable farming.",
                "Eligible farmers of Karnataka.",
                "Aadhaar\nBank Account",
                "https://raitamitra.karnataka.gov.in/",
                "Encourages modern and sustainable farming practices.",
                "Agriculture Development",
                "Karnataka",
                "Active",
                "2026"
        ));

        // 30. Uzhavar Pathukappu Thittam (Tamil Nadu)
        list.add(new GovernmentScheme(
                "Uzhavar Pathukappu Thittam",
                "Farmer welfare and social security.",
                "Eligible farmers of Tamil Nadu.",
                "Aadhaar\nIdentity Proof",
                "https://www.tn.gov.in/",
                "Provides welfare and social security benefits.",
                "Farmer Welfare",
                "Tamil Nadu",
                "Active",
                "2026"
        ));

        return list;
    }
}