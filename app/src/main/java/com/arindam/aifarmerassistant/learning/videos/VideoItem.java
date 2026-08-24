package com.arindam.aifarmerassistant.learning.videos;

public class VideoItem {

    private String title;
    private String description;
    private String youtubeUrl;

    public VideoItem(String title,
                     String description,
                     String youtubeUrl) {

        this.title = title;
        this.description = description;
        this.youtubeUrl = youtubeUrl;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getYoutubeUrl() {
        return youtubeUrl;
    }
}