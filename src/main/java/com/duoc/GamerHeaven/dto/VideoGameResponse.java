package com.duoc.GamerHeaven.dto;

import com.duoc.GamerHeaven.model.VideoGame;

public class VideoGameResponse {
    private Long id;
    private String title;
    private int price;
    private String platform;
    private boolean available;

    public static VideoGameResponse fromEntity(VideoGame v) {
        VideoGameResponse r = new VideoGameResponse();
        r.id = v.getId();
        r.title = v.getTitle();
        r.price = v.getPrice();
        r.platform = v.getPlatform();
        r.available = v.isAvailable();
        return r;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public int getPrice() {
        return price;
    }

    public String getPlatform() {
        return platform;
    }

    public boolean isAvailable() {
        return available;
    }
}

