package com.tunisguide.api;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class HourlyData {
    @SerializedName("relativehumidity_2m")
    private List<Double> relativeHumidity;

    @SerializedName("time")
    private List<String> time;

    public List<Double> getRelativeHumidity() { return relativeHumidity; }
    public List<String> getTime() { return time; }
}
