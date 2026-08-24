package com.arindam.aifarmerassistant.learning;

import java.util.ArrayList;
import java.util.List;

public class LearningRepository {

    public List<LearningItem> getItems() {

        List<LearningItem> list = new ArrayList<>();

        list.add(new LearningItem(
                "Farming Videos",
                "Watch farming tutorials",
                "VIDEO"));

        list.add(new LearningItem(
                "PDF Guides",
                "Download farming PDF guides",
                "PDF"));

        list.add(new LearningItem(
                "Articles",
                "Read agriculture articles",
                "ARTICLE"));

        list.add(new LearningItem(
                "Season-wise Learning",
                "Learn according to farming season",
                "SEASON"));

        list.add(new LearningItem(
                "Crop-wise Learning",
                "Learn crop cultivation",
                "CROP"));

        list.add(new LearningItem(
                "Disease Prevention",
                "Prevent crop diseases",
                "DISEASE"));

        list.add(new LearningItem(
                "Organic Farming",
                "Natural farming methods",
                "ORGANIC"));

        list.add(new LearningItem(
                "AI Farming Tips",
                "AI-powered agriculture tips",
                "AI"));

        return list;
    }
}