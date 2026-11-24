package com.tunisguide.api;

import com.google.gson.annotations.SerializedName;

public class CurrentData {
    @SerializedName("time")
    private String time;

    @SerializedName("temperature_2m")
    private double temperature;

    @SerializedName("relative_humidity_2m")
    private double relativeHumidity;

    @SerializedName("weather_code")
    private int weatherCode;

    @SerializedName("wind_speed_10m")
    private double windSpeed;

    public CurrentData() {}

    public CurrentData(String time, double temperature, double relativeHumidity, int weatherCode, double windSpeed) {
        this.time = time;
        this.temperature = temperature;
        this.relativeHumidity = relativeHumidity;
        this.weatherCode = weatherCode;
        this.windSpeed = windSpeed;
    }

    public String getTime() { return time; }
    public double getTemperature() { return temperature; }
    public double getRelativeHumidity() { return relativeHumidity; }
    public int getWeatherCode() { return weatherCode; }
    public double getWindSpeed() { return windSpeed; }
}
