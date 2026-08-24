package com.arindam.aifarmerassistant.calendar;

import java.util.ArrayList;
import java.util.List;

public class CropCalendarRepository {

    public List<CropCalendar> getCalendarData() {

        List<CropCalendar> list = new ArrayList<>();

        // ==========================
        // RICE
        // ==========================

        list.add(new CropCalendar(
                "Rice",
                "July",
                "Transplanting",
                "Maintain 2-5 cm standing water.",
                "Apply Urea 25 kg/acre.",
                "Watch for Brown Planthopper.",
                "October",
                "Avoid waterlogging after heavy rain."
        ));

        list.add(new CropCalendar(
                "Rice",
                "August",
                "Vegetative",
                "Irrigate every 5-7 days.",
                "Apply Potash 15 kg/acre.",
                "Monitor Leaf Folder.",
                "October",
                "Keep field weed free."
        ));

        // ==========================
        // WHEAT
        // ==========================

        list.add(new CropCalendar(
                "Wheat",
                "November",
                "Sowing",
                "Light irrigation after sowing.",
                "Apply DAP 50 kg/acre.",
                "Watch for Aphids.",
                "March",
                "Use certified seeds."
        ));

        list.add(new CropCalendar(
                "Wheat",
                "January",
                "Tillering",
                "Irrigate every 20 days.",
                "Apply Urea 30 kg/acre.",
                "Watch for Rust disease.",
                "March",
                "Avoid excess nitrogen."
        ));

        // ==========================
        // TOMATO
        // ==========================

        list.add(new CropCalendar(
                "Tomato",
                "September",
                "Vegetative",
                "Irrigate every 3 days.",
                "Apply NPK 19:19:19.",
                "Monitor Early Blight.",
                "December",
                "Remove infected leaves."
        ));

        list.add(new CropCalendar(
                "Tomato",
                "October",
                "Flowering",
                "Maintain uniform moisture.",
                "Apply Potassium Nitrate.",
                "Watch for Fruit Borer.",
                "December",
                "Support plants using stakes."
        ));

        // ==========================
        // POTATO
        // ==========================

        list.add(new CropCalendar(
                "Potato",
                "October",
                "Planting",
                "Light irrigation after planting.",
                "Apply DAP + MOP.",
                "Watch for Cutworm.",
                "January",
                "Use disease-free seed tubers."
        ));

        list.add(new CropCalendar(
                "Potato",
                "December",
                "Vegetative",
                "Irrigate every 6 days.",
                "Apply Urea 20 kg/acre.",
                "Watch for Late Blight.",
                "January",
                "Do earthing-up regularly."
        ));

        return list;
    }
}