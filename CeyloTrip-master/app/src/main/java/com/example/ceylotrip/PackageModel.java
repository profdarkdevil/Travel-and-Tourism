package com.example.ceylotrip;

public class PackageModel {
    String title, duration, price, imageUrl, category;

    public PackageModel(String title, String duration, String price, String imageUrl, String category) {
        this.title = title;
        this.duration = duration;
        this.price = price;
        this.imageUrl = imageUrl;
        this.category = category;
    }

    public String getTitle() { return title; }
    public String getDuration() { return duration; }
    public String getPrice() { return price; }
    public String getImageUrl() { return imageUrl; }

    public String getCategory() { return category; }
}