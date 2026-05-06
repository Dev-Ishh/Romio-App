package com.example.romio.model;

public class HotelModel {
    private int imageResId;
    private String name;
    private String location;
    private double rating;

    public HotelModel(int imageResId, String name, String location, double rating) {
        this.imageResId = imageResId;
        this.name = name;
        this.location = location;
        this.rating = rating;
    }

    public int getImageResId() { return imageResId; }
    public String getName() { return name; }
    public String getLocation() { return location; }
    public double getRating() { return rating; }


}

