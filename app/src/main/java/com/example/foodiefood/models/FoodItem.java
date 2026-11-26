package com.example.foodiefood.models;

import java.io.Serializable;

public class FoodItem implements Serializable {
    private String id;
    private String name;
    private String category;
    private String description;
    private double price;
    private double rating;
    private int imageResId;

    public FoodItem(String id, String name, String category, String description, double price, double rating, int imageResId) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.description = description;
        this.price = price;
        this.rating = rating;
        this.imageResId = imageResId;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public String getDescription() {
        return description;
    }

    public double getPrice() {
        return price;
    }

    public double getRating() {
        return rating;
    }

    public int getImageResId() {
        return imageResId;
    }
}
