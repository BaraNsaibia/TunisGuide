package com.tunisguide.api;

import com.google.gson.annotations.SerializedName;

public class WeatherResponse {
    @SerializedName("latitude")
    private double latitude;

    @SerializedName("longitude")
    private double longitude;

    @SerializedName("current")
    private CurrentData current;

    @SerializedName("current_weather")
    private CurrentWeather currentWeather;

    @SerializedName("hourly")
    private HourlyData hourly;

    public WeatherResponse() {}

    public WeatherResponse(CurrentWeather currentWeather, HourlyData hourly) {
        this.currentWeather = currentWeather;
        this.hourly = hourly;
    }

    public WeatherResponse(CurrentData current, CurrentWeather currentWeather, HourlyData hourly) {
        this.current = current;
        this.currentWeather = currentWeather;
        this.hourly = hourly;
    }

    public double getLatitude() { return latitude; }
    public double getLongitude() { return longitude; }
    public CurrentData getCurrent() { return current; }
    public CurrentWeather getCurrentWeather() { return currentWeather; }
    public HourlyData getHourly() { return hourly; }

    public double getCurrentHumidity() {
        if (current != null && current.getRelativeHumidity() > 0) {
            return current.getRelativeHumidity();
        }
        if (hourly != null && hourly.getRelativeHumidity() != null && !hourly.getRelativeHumidity().isEmpty()) {
            if (currentWeather != null && currentWeather.getTime() != null && hourly.getTime() != null) {
                String targetTimePrefix = currentWeather.getTime().length() >= 13 
                        ? currentWeather.getTime().substring(0, 13) 
                        : currentWeather.getTime();
                for (int i = 0; i < hourly.getTime().size(); i++) {
                    if (hourly.getTime().get(i).startsWith(targetTimePrefix)) {
                        if (i < hourly.getRelativeHumidity().size()) {
                            return hourly.getRelativeHumidity().get(i);
                        }
                    }
                }
            }
            return hourly.getRelativeHumidity().get(0);
        }
        return 55.0; // Sensible default if not populated
    }
}
