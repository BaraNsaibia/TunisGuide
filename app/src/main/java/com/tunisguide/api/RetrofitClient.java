package com.tunisguide.api;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class RetrofitClient {
    private static final String BASE_URL = "https://api.open-meteo.com/";
    private static Retrofit retrofit = null;
    private static WeatherApiService weatherService = null;

    public static synchronized WeatherApiService getWeatherService() {
        if (weatherService == null) {
            if (retrofit == null) {
                retrofit = new Retrofit.Builder()
                        .baseUrl(BASE_URL)
                        .addConverterFactory(GsonConverterFactory.create())
                        .build();
            }
            weatherService = retrofit.create(WeatherApiService.class);
        }
        return weatherService;
    }
}
