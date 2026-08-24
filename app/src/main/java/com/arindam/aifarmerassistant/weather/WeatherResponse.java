package com.arindam.aifarmerassistant.weather;

import com.google.gson.annotations.SerializedName;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class WeatherResponse {

    @SerializedName("name")
    private String cityName;

    @SerializedName("main")
    private Main main;

    @SerializedName("wind")
    private Wind wind;

    @SerializedName("sys")
    private Sys sys;

    @SerializedName("weather")
    private Weather[] weather;

    // =========================
    // Getters
    // =========================

    public String getCityName() {
        return cityName;
    }

    public double getTemperature() {
        return main != null ? main.temp : 0;
    }

    public double getFeelsLike() {
        return main != null ? main.feelsLike : getTemperature();
    }

    public int getHumidity() {
        return main != null ? main.humidity : 0;
    }

    public double getWindSpeed() {
        return wind != null ? wind.speed : 0;
    }

    public String getCondition() {

        if (weather != null && weather.length > 0) {
            return weather[0].description;
        }

        return "Unknown";
    }

    public String getSunriseTime() {

        if (sys == null) return "--";

        return formatTime(sys.sunrise);
    }

    public String getSunsetTime() {

        if (sys == null) return "--";

        return formatTime(sys.sunset);
    }

    private String formatTime(long unixTime) {

        Date date = new Date(unixTime * 1000);

        SimpleDateFormat sdf =
                new SimpleDateFormat("hh:mm a", Locale.getDefault());

        return sdf.format(date);
    }
    // =========================
    // Inner Classes
    // =========================

    public static class Main {

        @SerializedName("temp")
        private double temp;

        @SerializedName("humidity")
        private int humidity;

        @SerializedName("feels_like")
        private double feelsLike;

    }

    public static class Wind {

        @SerializedName("speed")
        private double speed;

    }

    public static class Sys {

        @SerializedName("sunrise")
        private long sunrise;

        @SerializedName("sunset")
        private long sunset;

    }

    public static class Weather {

        @SerializedName("description")
        private String description;

    }

}