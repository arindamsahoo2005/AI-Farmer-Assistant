package com.arindam.aifarmerassistant.fertilizer;

import java.util.ArrayList;
import java.util.List;

public class FertilizerRepository {

    public List<Fertilizer> getRecommendations() {

        List<Fertilizer> list = new ArrayList<>();

        // ==========================
        // RICE
        // ==========================

        list.add(new Fertilizer(
                "Rice",
                "Vegetative",
                "Brown Spot",
                "Urea + MOP",
                "50 kg/acre",
                "Vermicompost",
                "Avoid application before heavy rain.",
                "Apply in two equal splits.",
                1800
        ));

        list.add(new Fertilizer(
                "Rice",
                "Flowering",
                "Leaf Blast",
                "NPK 20:20:20",
                "30 kg/acre",
                "Compost",
                "Spray during evening.",
                "Apply after irrigation.",
                2000
        ));

        // ==========================
        // WHEAT
        // ==========================

        list.add(new Fertilizer(
                "Wheat",
                "Tillering",
                "Rust",
                "NPK 20:20:0",
                "60 kg/acre",
                "Compost",
                "Do not overuse nitrogen.",
                "Apply after irrigation.",
                2200
        ));

        list.add(new Fertilizer(
                "Wheat",
                "Flowering",
                "Healthy",
                "DAP",
                "40 kg/acre",
                "Farm Yard Manure",
                "Keep soil moist.",
                "Broadcast uniformly.",
                1800
        ));

        // ==========================
        // TOMATO
        // ==========================

        list.add(new Fertilizer(
                "Tomato",
                "Flowering",
                "Late Blight",
                "Potassium Nitrate",
                "25 kg/acre",
                "Neem Cake",
                "Avoid excessive nitrogen.",
                "Mix with irrigation water.",
                1500
        ));

        list.add(new Fertilizer(
                "Tomato",
                "Tillering",
                "Brown Spot",
                "NPK 19:19:19",
                "30 kg/acre",
                "Vermicompost",
                "Do not spray before rain.",
                "Apply near root zone.",
                1700
        ));

        list.add(new Fertilizer(
                "Tomato",
                "Vegetative",
                "Healthy",
                "Urea + Potash",
                "20 kg/acre",
                "Cow Dung Compost",
                "Apply in the morning.",
                "Split into two doses.",
                1400
        ));

        // ==========================
        // POTATO
        // ==========================

        list.add(new Fertilizer(
                "Potato",
                "Vegetative",
                "Early Blight",
                "DAP + MOP",
                "40 kg/acre",
                "Cow Dung Compost",
                "Do not apply on dry soil.",
                "Apply after light irrigation.",
                2000
        ));

        list.add(new Fertilizer(
                "Potato",
                "Flowering",
                "Healthy",
                "NPK 12:32:16",
                "35 kg/acre",
                "Vermicompost",
                "Avoid overwatering.",
                "Apply before earthing up.",
                1900
        ));

        return list;
    }
}