package com.arindam.aifarmerassistant;

import java.util.HashMap;

public class DiseaseDatabase {

    private static final HashMap<String, DiseaseInfo> database = new HashMap<>();

    static {

        // =====================================================
        // APPLE
        // =====================================================

        database.put(
                "Apple___Apple_scab",
                new DiseaseInfo(
                        "Apple Scab",
                        "• Spray Captan or Mancozeb fungicide.\n" +
                                "• Remove infected leaves and fruits.\n" +
                                "• Prune infected branches.",
                        "• Plant resistant varieties.\n" +
                                "• Improve air circulation.\n" +
                                "• Avoid overhead irrigation."
                )
        );

        database.put(
                "Apple___Black_rot",
                new DiseaseInfo(
                        "Apple Black Rot",
                        "• Remove infected fruits.\n" +
                                "• Spray Copper fungicide.\n" +
                                "• Destroy infected branches.",
                        "• Keep orchard clean.\n" +
                                "• Prune regularly.\n" +
                                "• Avoid fruit injuries."
                )
        );

        database.put(
                "Apple___Cedar_apple_rust",
                new DiseaseInfo(
                        "Apple Cedar Rust",
                        "• Spray Sulfur fungicide.\n" +
                                "• Remove nearby cedar trees.\n" +
                                "• Spray during spring.",
                        "• Plant resistant varieties.\n" +
                                "• Monitor orchard regularly.\n" +
                                "• Remove infected leaves."
                )
        );

        database.put(
                "Apple___healthy",
                new DiseaseInfo(
                        "Healthy Apple",
                        "No treatment required.",
                        "• Continue irrigation.\n" +
                                "• Apply balanced fertilizer.\n" +
                                "• Monitor regularly."
                )
        );

        // =====================================================
        // BLUEBERRY
        // =====================================================

        database.put(
                "Blueberry___healthy",
                new DiseaseInfo(
                        "Healthy Blueberry",
                        "No treatment required.",
                        "• Maintain soil moisture.\n" +
                                "• Apply compost.\n" +
                                "• Inspect regularly."
                )
        );

        // =====================================================
        // CHERRY
        // =====================================================

        database.put(
                "Cherry_(including_sour)___Powdery_mildew",
                new DiseaseInfo(
                        "Cherry Powdery Mildew",
                        "• Spray Sulfur fungicide.\n" +
                                "• Remove infected leaves.\n" +
                                "• Improve air circulation.",
                        "• Avoid overcrowding.\n" +
                                "• Prune regularly.\n" +
                                "• Avoid excess nitrogen."
                )
        );

        database.put(
                "Cherry_(including_sour)___healthy",
                new DiseaseInfo(
                        "Healthy Cherry",
                        "No treatment required.",
                        "• Continue irrigation.\n" +
                                "• Apply nutrients.\n" +
                                "• Monitor leaves."
                )
        );

        // =====================================================
        // CORN
        // =====================================================

        database.put(
                "Corn_(maize)___Cercospora_leaf_spot Gray_leaf_spot",
                new DiseaseInfo(
                        "Corn Gray Leaf Spot",
                        "• Spray Azoxystrobin.\n" +
                                "• Remove infected leaves.\n" +
                                "• Rotate crops.",
                        "• Plant resistant hybrids.\n" +
                                "• Improve drainage.\n" +
                                "• Avoid excessive moisture."
                )
                );
                database.put(
                        "Corn_(maize)___Common_rust_",
                        new DiseaseInfo(
                                "Corn Common Rust",
                                "• Spray Propiconazole fungicide.\n" +
                                        "• Remove infected leaves.\n" +
                                        "• Apply fungicide early.",
                                "• Use resistant hybrids.\n" +
                                        "• Rotate crops.\n" +
                                        "• Monitor the field regularly."
                        )
                );

        database.put(
                "Corn_(maize)___Northern_Leaf_Blight",
                new DiseaseInfo(
                        "Corn Northern Leaf Blight",
                        "• Spray Mancozeb or Azoxystrobin.\n" +
                                "• Remove infected plants.\n" +
                                "• Maintain field sanitation.",
                        "• Rotate crops.\n" +
                                "• Plant resistant varieties.\n" +
                                "• Avoid excessive irrigation."
                )
        );

        database.put(
                "Corn_(maize)___healthy",
                new DiseaseInfo(
                        "Healthy Corn",
                        "No treatment required.",
                        "• Continue balanced fertilization.\n" +
                                "• Irrigate properly.\n" +
                                "• Monitor pests regularly."
                )
        );

        // =====================================================
        // GRAPE
        // =====================================================

        database.put(
                "Grape___Black_rot",
                new DiseaseInfo(
                        "Grape Black Rot",
                        "• Spray Captan or Mancozeb.\n" +
                                "• Remove infected fruits.\n" +
                                "• Destroy infected vines.",
                        "• Prune regularly.\n" +
                                "• Improve air circulation.\n" +
                                "• Avoid overhead watering."
                )
        );

        database.put(
                "Grape___Esca_(Black_Measles)",
                new DiseaseInfo(
                        "Grape Esca (Black Measles)",
                        "• Remove infected vines.\n" +
                                "• Apply fungicide if recommended.\n" +
                                "• Improve vineyard hygiene.",
                        "• Sterilize pruning tools.\n" +
                                "• Avoid pruning wounds.\n" +
                                "• Monitor vineyard frequently."
                )
        );

        database.put(
                "Grape___Leaf_blight_(Isariopsis_Leaf_Spot)",
                new DiseaseInfo(
                        "Grape Leaf Blight",
                        "• Spray Copper fungicide.\n" +
                                "• Remove infected leaves.\n" +
                                "• Improve ventilation.",
                        "• Maintain proper spacing.\n" +
                                "• Remove fallen leaves.\n" +
                                "• Avoid overcrowding."
                )
        );

        database.put(
                "Grape___healthy",
                new DiseaseInfo(
                        "Healthy Grape",
                        "No treatment required.",
                        "• Continue irrigation.\n" +
                                "• Apply balanced fertilizer.\n" +
                                "• Inspect vines regularly."
                )
        );

        // =====================================================
        // ORANGE
        // =====================================================

        database.put(
                "Orange___Haunglongbing_(Citrus_greening)",
                new DiseaseInfo(
                        "Orange Citrus Greening",
                        "• Remove infected trees.\n" +
                                "• Control psyllid insects.\n" +
                                "• Use disease-free nursery plants.",
                        "• Monitor the orchard regularly.\n" +
                                "• Remove infected branches.\n" +
                                "• Maintain orchard sanitation."
                )
        );

        // =====================================================
        // PEACH
        // =====================================================

        database.put(
                "Peach___Bacterial_spot",
                new DiseaseInfo(
                        "Peach Bacterial Spot",
                        "• Spray Copper bactericide.\n" +
                                "• Remove infected leaves.\n" +
                                "• Avoid excessive watering.",
                        "• Improve air circulation.\n" +
                                "• Plant resistant varieties.\n" +
                                "• Avoid leaf wetness."
                )
        );

        database.put(
                "Peach___healthy",
                new DiseaseInfo(
                        "Healthy Peach",
                        "No treatment required.",
                        "• Continue balanced nutrition.\n" +
                                "• Irrigate properly.\n" +
                                "• Monitor for insects."
                )
        );

        // =====================================================
        // PEPPER
        // =====================================================

        database.put(
                "Pepper__bell___Bacterial_spot",
                new DiseaseInfo(
                        "Pepper Bell - Bacterial Spot",
                        "• Spray copper-based bactericide.\n" +
                                "• Remove infected leaves.\n" +
                                "• Avoid overhead irrigation.\n" +
                                "• Destroy severely infected plants.",
                        "• Use certified disease-free seeds.\n" +
                                "• Practice crop rotation.\n" +
                                "• Keep the field clean.\n" +
                                "• Avoid working with wet plants."
                )
        );

        database.put(
                "Pepper_bell___healthy",
                new DiseaseInfo(
                        "Healthy Pepper",
                        "No treatment required.",
                        "• Continue irrigation.\n" +
                                "• Apply balanced fertilizer.\n" +
                                "• Inspect plants regularly."
                )
        );
        // =====================================================
        // POTATO
        // =====================================================

        database.put(
                "Potato___Early_blight",
                new DiseaseInfo(
                        "Potato Early Blight",
                        "• Spray Mancozeb or Chlorothalonil.\n" +
                                "• Remove infected leaves.\n" +
                                "• Apply fungicide every 7–10 days.",
                        "• Rotate crops.\n" +
                                "• Avoid overhead irrigation.\n" +
                                "• Use certified seed potatoes."
                )
        );

        database.put(
                "Potato___Late_blight",
                new DiseaseInfo(
                        "Potato Late Blight",
                        "• Spray Metalaxyl or Copper fungicide.\n" +
                                "• Destroy infected plants.\n" +
                                "• Improve field drainage.",
                        "• Plant resistant varieties.\n" +
                                "• Avoid waterlogging.\n" +
                                "• Monitor fields after rainfall."
                )
        );

        database.put(
                "Potato___healthy",
                new DiseaseInfo(
                        "Healthy Potato",
                        "No treatment required.",
                        "• Continue balanced fertilization.\n" +
                                "• Irrigate properly.\n" +
                                "• Monitor plants regularly."
                )
        );

        // =====================================================
        // RASPBERRY
        // =====================================================

        database.put(
                "Raspberry___healthy",
                new DiseaseInfo(
                        "Healthy Raspberry",
                        "No treatment required.",
                        "• Prune regularly.\n" +
                                "• Maintain soil moisture.\n" +
                                "• Inspect for insects."
                )
        );

        // =====================================================
        // SOYBEAN
        // =====================================================

        database.put(
                "Soybean___healthy",
                new DiseaseInfo(
                        "Healthy Soybean",
                        "No treatment required.",
                        "• Apply balanced fertilizer.\n" +
                                "• Rotate crops.\n" +
                                "• Monitor pests regularly."
                )
        );

        // =====================================================
        // SQUASH
        // =====================================================

        database.put(
                "Squash___Powdery_mildew",
                new DiseaseInfo(
                        "Squash Powdery Mildew",
                        "• Spray Sulfur fungicide.\n" +
                                "• Remove infected leaves.\n" +
                                "• Improve air circulation.",
                        "• Avoid overcrowding.\n" +
                                "• Water at soil level.\n" +
                                "• Inspect plants weekly."
                )
        );

        // =====================================================
        // STRAWBERRY
        // =====================================================

        database.put(
                "Strawberry___Leaf_scorch",
                new DiseaseInfo(
                        "Strawberry Leaf Scorch",
                        "• Spray Copper fungicide.\n" +
                                "• Remove infected leaves.\n" +
                                "• Improve drainage.",
                        "• Use disease-free plants.\n" +
                                "• Avoid excessive watering.\n" +
                                "• Remove plant debris."
                )
        );

        database.put(
                "Strawberry___healthy",
                new DiseaseInfo(
                        "Healthy Strawberry",
                        "No treatment required.",
                        "• Continue irrigation.\n" +
                                "• Apply compost.\n" +
                                "• Monitor regularly."
                )
        );

        // =====================================================
        // TOMATO
        // =====================================================

        database.put(
                "Tomato___Bacterial_spot",
                new DiseaseInfo(
                        "Tomato Bacterial Spot",
                        "• Spray Copper bactericide.\n" +
                                "• Remove infected leaves.\n" +
                                "• Destroy severely infected plants.",
                        "• Use certified seeds.\n" +
                                "• Avoid overhead watering.\n" +
                                "• Rotate crops."
                )
        );

        database.put(
                "Tomato___Early_blight",
                new DiseaseInfo(
                        "Tomato Early Blight",
                        "• Spray Mancozeb or Chlorothalonil.\n" +
                                "• Remove infected leaves.\n" +
                                "• Apply fungicide regularly.",
                        "• Rotate crops.\n" +
                                "• Avoid leaf wetness.\n" +
                                "• Keep the field clean."
                )
        );

        database.put(
                "Tomato___Late_blight",
                new DiseaseInfo(
                        "Tomato Late Blight",
                        "• Spray Metalaxyl fungicide.\n" +
                                "• Destroy infected plants.\n" +
                                "• Improve air circulation.",
                        "• Avoid excessive moisture.\n" +
                                "• Monitor after rainfall.\n" +
                                "• Use resistant varieties."
                )
        );

        database.put(
                "Tomato___Leaf_Mold",
                new DiseaseInfo(
                        "Tomato Leaf Mold",
                        "• Spray Chlorothalonil.\n" +
                                "• Remove infected leaves.\n" +
                                "• Reduce humidity.",
                        "• Improve ventilation.\n" +
                                "• Avoid overcrowding.\n" +
                                "• Water early in the day."
                )
        );

        database.put(
                "Tomato___Septoria_leaf_spot",
                new DiseaseInfo(
                        "Tomato Septoria Leaf Spot",
                        "• Spray Copper fungicide.\n" +
                                "• Remove infected foliage.\n" +
                                "• Apply fungicide every week.",
                        "• Rotate crops.\n" +
                                "• Keep leaves dry.\n" +
                                "• Remove crop debris."
                )
        );
        database.put(
                "Tomato___Target_Spot",
                new DiseaseInfo(
                        "Tomato Target Spot",
                        "• Spray Azoxystrobin or Chlorothalonil.\n" +
                                "• Remove infected leaves.\n" +
                                "• Improve air circulation.",
                        "• Avoid overhead irrigation.\n" +
                                "• Maintain proper spacing.\n" +
                                "• Rotate crops regularly."
                )
        );

        database.put(
                "Tomato___Spider_mites Two-spotted_spider_mite",
                new DiseaseInfo(
                        "Tomato Spider Mites",
                        "• Spray neem oil or insecticidal soap.\n" +
                                "• Use miticides if infestation is severe.\n" +
                                "• Remove heavily damaged leaves.",
                        "• Monitor plants regularly.\n" +
                                "• Keep plants healthy.\n" +
                                "• Encourage beneficial insects."
                )
        );

        database.put(
                "Tomato___Tomato_Yellow_Leaf_Curl_Virus",
                new DiseaseInfo(
                        "Tomato Yellow Leaf Curl Virus",
                        "• Remove infected plants immediately.\n" +
                                "• Control whiteflies.\n" +
                                "• Use virus-free seedlings.",
                        "• Install insect nets.\n" +
                                "• Monitor whiteflies.\n" +
                                "• Grow resistant varieties."
                )
        );

        database.put(
                "Tomato___Tomato_mosaic_virus",
                new DiseaseInfo(
                        "Tomato Mosaic Virus",
                        "• Remove infected plants.\n" +
                                "• Disinfect gardening tools.\n" +
                                "• Never compost infected plants.",
                        "• Use certified virus-free seeds.\n" +
                                "• Wash hands before handling plants.\n" +
                                "• Avoid tobacco contamination."
                )
        );

        database.put(
                "Tomato___healthy",
                new DiseaseInfo(
                        "Healthy Tomato",
                        "No treatment required.",
                        "• Continue balanced fertilization.\n" +
                                "• Water regularly.\n" +
                                "• Inspect plants frequently."
                )
        );

    }

    public static DiseaseInfo getDisease(String key) {

        // Exact match
        DiseaseInfo info = database.get(key);

        if (info != null)
            return info;

        // Remove commas
        info = database.get(key.replace(",", ""));

        if (info != null)
            return info;

        // Replace comma with underscore
        info = database.get(key.replace(",", "_"));

        if (info != null)
            return info;

        // Replace comma with double underscore
        info = database.get(key.replace(",", "__"));

        if (info != null)
            return info;

        // Print the key to Logcat
        System.out.println("Database Key Not Found : " + key);

        return new DiseaseInfo(
                key,
                "Treatment information not available.",
                "Prevention information not available."
        );
    }




}
