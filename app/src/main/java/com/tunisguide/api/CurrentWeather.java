package com.tunisguide.api;

import com.google.gson.annotations.SerializedName;

public class CurrentWeather {
    @SerializedName("temperature")
    private double temperature;

    @SerializedName("windspeed")
    private double windspeed;

    @SerializedName("winddirection")
    private double winddirection;

    @SerializedName("weathercode")
    private int weatherCode;

    @SerializedName("is_day")
    private int isDay;

    @SerializedName("time")
    private String time;

    public CurrentWeather() {
    }

    public CurrentWeather(double temperature, double windspeed, double winddirection, int weatherCode, int isDay, String time) {
        this.temperature = temperature;
        this.windspeed = windspeed;
        this.winddirection = winddirection;
        this.weatherCode = weatherCode;
        this.isDay = isDay;
        this.time = time;
    }

    public double getTemperature() { return temperature; }
    public double getWindspeed() { return windspeed; }
    public double getWinddirection() { return winddirection; }
    public int getWeatherCode() { return weatherCode; }
    public int getIsDay() { return isDay; }
    public String getTime() { return time; }

    public String getWeatherDescription() {
        switch (weatherCode) {
            case 0: return "Clear Sky";
            case 1: return "Mainly Clear";
            case 2: return "Partly Cloudy";
            case 3: return "Overcast";
            case 45: case 48: return "Foggy";
            case 51: case 53: case 55: return "Drizzle";
            case 61: case 63: case 65: return "Rain Showers";
            case 71: case 73: case 75: return "Snow Fall";
            case 80: case 81: case 82: return "Rain Showers";
            case 95: case 96: case 99: return "Thunderstorm";
            default: return "Pleasant";
        }
    }
}
