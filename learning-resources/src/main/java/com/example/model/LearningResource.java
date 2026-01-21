package com.example.model;

public class LearningResource {
    private String title;
    private String type;
    private String level;
    private String url;

    public LearningResource(String title, String type, String level, String url) {
        this.title = title;
        this.type = type;
        this.level = level;
        this.url = url;
    }

    // getteri și setteri
    public String getTitle() { return title; }
    public String getType() { return type; }
    public String getLevel() { return level; }
    public String getUrl() { return url; }

    public void setTitle(String title) { this.title = title; }
    public void setType(String type) { this.type = type; }
    public void setLevel(String level) { this.level = level; }
    public void setUrl(String url) { this.url = url; }
}
