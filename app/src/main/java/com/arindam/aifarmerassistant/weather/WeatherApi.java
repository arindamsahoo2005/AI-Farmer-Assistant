package com.arindam.aifarmerassistant.weather;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface WeatherApi {
    @GET("weather")
    Call<WeatherResponse> getCurrentWeather(@Query("lat") double latitude, @Query("lon") double longitude, @Query("appid") String apiKey, @Query("units") String units);

    @GET("forecast")
    Call<ForecastResponse> getForecast(@Query("lat") double latitude, @Query("lon") double longitude, @Query("appid") String apiKey, @Query("units") String units, @Query("cnt") int count);

    @GET("https://api.openweathermap.org/data/3.0/onecall")
    Call<OneCallResponse> getOneCall(@Query("lat") double latitude, @Query("lon") double longitude, @Query("appid") String apiKey, @Query("units") String units, @Query("exclude") String exclude);
}
