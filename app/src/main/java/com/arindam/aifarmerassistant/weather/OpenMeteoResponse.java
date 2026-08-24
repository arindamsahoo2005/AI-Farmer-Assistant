package com.arindam.aifarmerassistant.weather;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class OpenMeteoResponse {
    @SerializedName("current") public Current current;
    @SerializedName("hourly") public Hourly hourly;
    @SerializedName("daily") public Daily daily;

    public static class Current {
        @SerializedName("temperature_2m") public double temperature;
        @SerializedName("apparent_temperature") public double apparentTemperature;
        @SerializedName("relative_humidity_2m") public int humidity;
        @SerializedName("wind_speed_10m") public double windSpeed;
        @SerializedName("weather_code") public int weatherCode;
        @SerializedName("uv_index") public double uvIndex;
        @SerializedName("is_day") public int isDay;
    }
    public static class Hourly {
        public List<String> time;
        @SerializedName("temperature_2m") public List<Double> temperature;
        @SerializedName("precipitation_probability") public List<Integer> precipitationProbability;
        @SerializedName("weather_code") public List<Integer> weatherCode;
        @SerializedName("relative_humidity_2m") public List<Integer> humidity;
        @SerializedName("wind_speed_10m") public List<Double> windSpeed;
    }
    public static class Daily {
        public List<String> time;
        @SerializedName("weather_code") public List<Integer> weatherCode;
        @SerializedName("temperature_2m_max") public List<Double> maxTemperature;
        @SerializedName("temperature_2m_min") public List<Double> minTemperature;
        @SerializedName("precipitation_probability_max") public List<Integer> precipitationProbability;
        @SerializedName("precipitation_sum") public List<Double> precipitation;
        @SerializedName("uv_index_max") public List<Double> uvIndex;
        @SerializedName("sunrise") public List<String> sunrise;
        @SerializedName("sunset") public List<String> sunset;
        @SerializedName("wind_speed_10m_max") public List<Double> windSpeed;
    }
}
