package com.duoc.GamerHeaven.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "video_games")
public class VideoGame {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private int price;

    @Column(nullable = false)
    private String platform;

    @Column(nullable = false)
    private boolean available;

    protected VideoGame() {}

    public VideoGame(String title, int price, String platform, boolean available) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("title is required");
        }
        this.title = title;
        this.price = price;
        this.platform = platform;
        this.available = available;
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

    public void updateFrom(VideoGame other) {
        if (other == null) return;
        if (other.title != null && !other.title.isBlank()) this.title = other.title;
        this.price = other.price;
        if (other.platform != null) this.platform = other.platform;
        this.available = other.available;
    }
}

