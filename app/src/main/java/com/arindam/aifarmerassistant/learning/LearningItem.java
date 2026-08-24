package com.arindam.aifarmerassistant.learning;

public class LearningItem {

    private String title;
    private String description;
    private String type;

    public LearningItem(String title,
                        String description,
                        String type) {

        this.title = title;
        this.description = description;
        this.type = type;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getType() {
        return type;
    }
}