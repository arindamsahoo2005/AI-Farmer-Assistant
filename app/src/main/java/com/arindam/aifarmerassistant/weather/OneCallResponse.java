package com.arindam.aifarmerassistant.weather;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/** OpenWeather One Call 3.0 response. The app falls back to the free 5-day endpoint if unavailable. */
public class OneCallResponse {
    @SerializedName("current") public Current current;
    @SerializedName("hourly") public List<Hourly> hourly;
    @SerializedName("daily") public List<Daily> daily;
    @SerializedName("alerts") public List<Alert> alerts;

    public static class Current {
        @SerializedName("dt") public long dt;
        @SerializedName("temp") public double temp;
        @SerializedName("feels_like") public double feelsLike;
        @SerializedName("humidity") public int humidity;
        @SerializedName("wind_speed") public double windSpeed;
        @SerializedName("uvi") public double uvi;
        @SerializedName("sunrise") public long sunrise;
        @SerializedName("sunset") public long sunset;
        @SerializedName("weather") public List<Weather> weather;
    }
    public static class Hourly {
        @SerializedName("dt") public long dt;
        @SerializedName("temp") public double temp;
        @SerializedName("pop") public double pop;
        @SerializedName("rain") public Rain rain;
        @SerializedName("weather") public List<Weather> weather;
    }
    public static class Daily {
        @SerializedName("dt") public long dt;
        @SerializedName("temp") public Temp temp;
        @SerializedName("humidity") public int humidity;
        @SerializedName("wind_speed") public double windSpeed;
        @SerializedName("uvi") public double uvi;
        @SerializedName("pop") public double pop;
        @SerializedName("rain") public Double rain;
        @SerializedName("weather") public List<Weather> weather;
    }
    public static class Temp {
        @SerializedName("min") public double min;
        @SerializedName("max") public double max;
        @SerializedName("day") public double day;
        @SerializedName("feels_like") public double feelsLike;
    }
    public static class Rain {
        @SerializedName("1h") public Double oneHour;
        @SerializedName("3h") public Double threeHour;
    }
    public static class Weather {
        @SerializedName("id") public int id;
        @SerializedName("main") public String main;
        @SerializedName("description") public String description;
        @SerializedName("icon") public String icon;
    }
    public static class Alert {
        @SerializedName("sender_name") public String senderName;
        @SerializedName("event") public String event;
        @SerializedName("description") public String description;
        @SerializedName("start") public long start;
        @SerializedName("end") public long end;
    }
}
