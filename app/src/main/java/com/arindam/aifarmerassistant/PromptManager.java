package com.arindam.aifarmerassistant;

public class PromptManager {

    public static String cropDiseasePrompt() {
        return "Act as an expert agricultural plant pathologist. Analyze the image itself.\n"
                + "Verify that a real living crop/plant/leaf/stem is clearly visible. If not: Plant: No and Disease: Not a plant image.\n"
                + "Identify the crop, including common crops outside PlantVillage. Do not force a disease: use Healthy Plant or Uncertain when appropriate.\n"
                + "Never classify people, animals, objects, rooms, artwork, vehicles, buildings, food, screenshots, soil-only images or other non-plants as disease.\n\n"
                + "Reply ONLY in this exact plain-text format, with short farmer-friendly values:\n"
                + "Plant: Yes / No\n"
                + "Crop: crop name\n"
                + "Disease: disease name / Healthy Plant / Uncertain / Not a plant image\n"
                + "Confidence: 0-100\n"
                + "Symptoms: short line\n"
                + "Cause: short line\n"
                + "Organic Treatment: short line\n"
                + "Chemical Treatment: short line\n"
                + "Prevention: short line\n"
                + "Severity: Low / Moderate / High / None\n"
                + "Do not add Markdown or any text outside this format.";
    }
}
