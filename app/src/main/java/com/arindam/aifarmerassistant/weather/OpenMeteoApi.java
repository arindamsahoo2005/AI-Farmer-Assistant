package com.arindam.aifarmerassistant.weather;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface OpenMeteoApi {
    @GET("https://api.open-meteo.com/v1/forecast")
    Call<OpenMeteoResponse> getForecast(
            @Query("latitude") double latitude,
            @Query("longitude") double longitude,
            @Query("current") String current,
            @Query("hourly") String hourly,
            @Query("daily") String daily,
            @Query("forecast_days") int forecastDays,
            @Query("timezone") String timezone,
            @Query("temperature_unit") String temperatureUnit,
            @Query("wind_speed_unit") String windSpeedUnit);
}
