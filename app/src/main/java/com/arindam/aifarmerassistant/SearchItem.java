package com.arindam.aifarmerassistant;

public class SearchItem {

    private final String title;
    private final int icon;

    public SearchItem(String title, int icon) {
        this.title = title;
        this.icon = icon;
    }

    public String getTitle() {
        return title;
    }

    public int getIcon() {
        return icon;
    }
}