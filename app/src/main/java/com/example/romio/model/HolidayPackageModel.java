package com.example.romio.model;
public class HolidayPackageModel {

    private String title, location, duration, price;
    private int imageResId;
    private String keyHighlights;
    private String tourSpots;
    private String travelDates;

    // ✅ Full Constructor
    public HolidayPackageModel(String title, String location, String duration, String price,
                               int imageResId, String keyHighlights, String tourSpots, String travelDates) {
        this.title = title;
        this.location = location;
        this.duration = duration;
        this.price = price;
        this.imageResId = imageResId;
        this.keyHighlights = keyHighlights;
        this.tourSpots = tourSpots;
        this.travelDates = travelDates;
    }

    // Getters and setters
    public String getKeyHighlights() { return keyHighlights; }
    public void setKeyHighlights(String keyHighlights) { this.keyHighlights = keyHighlights; }

    public String getTourSpots() { return tourSpots; }
    public void setTourSpots(String tourSpots) { this.tourSpots = tourSpots; }

    public String getTravelDates() { return travelDates; }
    public void setTravelDates(String travelDates) { this.travelDates = travelDates; }

    public String getTitle() { return title; }
    public String getLocation() { return location; }
    public String getDuration() { return duration; }
    public String getPrice() { return price; }
    public int getImageResId() { return imageResId; }
}
