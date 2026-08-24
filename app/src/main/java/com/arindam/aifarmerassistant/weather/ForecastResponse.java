package com.arindam.aifarmerassistant.weather;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class ForecastResponse {
    @SerializedName("city") public City city;
    @SerializedName("list") public List<Item> list;

    public static class City { @SerializedName("name") public String name; }
    public static class Item {
        @SerializedName("dt") public long dt;
        @SerializedName("main") public Main main;
        @SerializedName("weather") public List<Weather> weather;
    }
    public static class Main { @SerializedName("temp") public double temp; }
    public static class Weather { @SerializedName("description") public String description; }
}
