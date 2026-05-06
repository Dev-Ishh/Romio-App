package com.example.romio.model;

import java.io.Serializable;

public class HotelModelPlus implements Serializable {
    private String name;
    private String location;
    private int price;
    private float rating;
    private String description;
    private int imageResourceId;
    private int totalNights;

    public HotelModelPlus(String name, String location, int price, float rating, String description, int imageResourceId) {
        this.name = name;
        this.location = location;
        this.price = price;
        this.rating = rating;
        this.description = description;
        this.imageResourceId = imageResourceId;
        this.totalNights = 1;
    }

    public String getName() { return name; }
    public String getLocation() { return location; }
    public int getPrice() { return price; }
    public float getRating() { return rating; }
    public String getDescription() { return description; }
    public int getImageResourceId() { return imageResourceId; }
    public int getTotalNights() { return totalNights; }
    public void setTotalNights(int totalNights) { this.totalNights = totalNights; }
}
