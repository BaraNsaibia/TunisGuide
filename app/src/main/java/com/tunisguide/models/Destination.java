package com.tunisguide.models;

import java.io.Serializable;
import java.util.List;

public class Destination implements Serializable {
    private int id;
    private String name;
    private String governorate;
    private String category;
    private int imageResId;
    private String imageResourceName;
    private String shortDescription;
    private String fullDescription;
    private String historicalOverview;
    private List<String> attractions;
    private double latitude;
    private double longitude;
    private float rating;
    private int reviewCount;
    private boolean isFeatured;
    private boolean isPopular;
    private boolean isFavorite;
    private float userRating = 0f;

    public Destination(int id, String name, String governorate, String category,
                       int imageResId, String imageResourceName,
                       String shortDescription, String fullDescription,
                       String historicalOverview, List<String> attractions,
                       double latitude, double longitude,
                       float rating, int reviewCount,
                       boolean isFeatured, boolean isPopular) {
        this.id = id;
        this.name = name;
        this.governorate = governorate;
        this.category = category;
        this.imageResId = imageResId;
        this.imageResourceName = imageResourceName;
        this.shortDescription = shortDescription;
        this.fullDescription = fullDescription;
        this.historicalOverview = historicalOverview;
        this.attractions = attractions;
        this.latitude = latitude;
        this.longitude = longitude;
        this.rating = rating;
        this.reviewCount = reviewCount;
        this.isFeatured = isFeatured;
        this.isPopular = isPopular;
        this.isFavorite = false;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getGovernorate() { return governorate; }
    public String getCategory() { return category; }
    public int getImageResId() { return imageResId; }
    public String getImageResourceName() { return imageResourceName; }
    public String getShortDescription() { return shortDescription; }
    public String getFullDescription() { return fullDescription; }
    public String getHistoricalOverview() { return historicalOverview; }
    public List<String> getAttractions() { return attractions; }
    public double getLatitude() { return latitude; }
    public double getLongitude() { return longitude; }
    public float getRating() { return rating; }
    public int getReviewCount() { return reviewCount; }
    public boolean isFeatured() { return isFeatured; }
    public boolean isPopular() { return isPopular; }
    public boolean isFavorite() { return isFavorite; }
    public void setFavorite(boolean favorite) { isFavorite = favorite; }

    public float getUserRating() { return userRating; }
    public void setUserRating(float userRating) { this.userRating = userRating; }
    public boolean hasUserRated() { return userRating > 0f; }

    public float getEffectiveRating() {
        if (userRating > 0f) {
            return (float) (((double) rating * reviewCount + userRating) / (reviewCount + 1));
        }
        return rating;
    }

    public int getEffectiveReviewCount() {
        return userRating > 0f ? reviewCount + 1 : reviewCount;
    }
}
