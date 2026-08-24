package com.arindam.aifarmerassistant.weather;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class RetrofitClient {

    private static final String BASE_URL =
            "https://api.openweathermap.org/data/2.5/";

    private static Retrofit retrofit;
    private static Retrofit openMeteoRetrofit;

    private RetrofitClient() {

        // Prevent instantiation

    }

    public static OpenMeteoApi getOpenMeteoApi() {
        if (openMeteoRetrofit == null) {
            openMeteoRetrofit = new Retrofit.Builder()
                    .baseUrl("https://api.open-meteo.com/")
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }
        return openMeteoRetrofit.create(OpenMeteoApi.class);
    }

    public static WeatherApi getWeatherApi() {

        if (retrofit == null) {

            retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .addConverterFactory(
                            GsonConverterFactory.create()
                    )
                    .build();

        }

        return retrofit.create(WeatherApi.class);

    }

}