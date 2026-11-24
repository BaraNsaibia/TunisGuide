package com.tunisguide.api;

import com.google.gson.annotations.SerializedName;

public class WeatherResponse {
    @SerializedName("latitude")
    private double latitude;

    @SerializedName("longitude")
    private double longitude;

    @SerializedName("current_weather")
    private CurrentWeather currentWeather;

    @SerializedName("hourly")
    private HourlyData hourly;

    public double getLatitude() { return latitude; }
    public double getLongitude() { return longitude; }
    public CurrentWeather getCurrentWeather() { return currentWeather; }
    public HourlyData getHourly() { return hourly; }

    public double getCurrentHumidity() {
        if (hourly != null && hourly.getRelativeHumidity() != null && !hourly.getRelativeHumidity().isEmpty()) {
            return hourly.getRelativeHumidity().get(0);
        }
        return 55.0; // Sensible default if not populated
    }
}
