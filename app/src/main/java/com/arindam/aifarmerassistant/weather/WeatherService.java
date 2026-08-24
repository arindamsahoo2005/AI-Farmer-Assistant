package com.arindam.aifarmerassistant.weather;

import retrofit2.Call;
import retrofit2.Callback;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

public class WeatherService {
    private static final String API_KEY = "61fb31f3e197b42d12d63512b356ab40";
    private final WeatherApi weatherApi = RetrofitClient.getWeatherApi();
    private final OpenMeteoApi openMeteoApi = RetrofitClient.getOpenMeteoApi();

    public void getCurrentWeather(double latitude, double longitude, Callback<WeatherResponse> callback) {
        weatherApi.getCurrentWeather(latitude, longitude, API_KEY, "metric").enqueue(callback);
    }

    public void getForecast(double latitude, double longitude, Callback<ForecastResponse> callback) {
        weatherApi.getForecast(latitude, longitude, API_KEY, "metric", 40).enqueue(callback);
    }

    public void getOneCall(double latitude, double longitude, Callback<OneCallResponse> callback) {
        weatherApi.getOneCall(latitude, longitude, API_KEY, "metric", "minutely").enqueue(callback);
    }

    /** Free fallback with reliable hourly + 7-day data and no API key. */
    public void getOpenMeteo(double latitude, double longitude, Callback<OneCallResponse> callback) {
        openMeteoApi.getForecast(latitude, longitude,
                "temperature_2m,apparent_temperature,relative_humidity_2m,wind_speed_10m,weather_code,uv_index,is_day",
                "temperature_2m,precipitation_probability,weather_code,relative_humidity_2m,wind_speed_10m",
                "weather_code,temperature_2m_max,temperature_2m_min,precipitation_probability_max,precipitation_sum,uv_index_max,sunrise,sunset,wind_speed_10m_max",
                7, "auto", "celsius", "ms").enqueue(new Callback<OpenMeteoResponse>() {
            @Override public void onResponse(Call<OpenMeteoResponse> call, retrofit2.Response<OpenMeteoResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    callback.onResponse(null, retrofit2.Response.success(convert(response.body())));
                } else {
                    callback.onFailure(null, new RuntimeException("Open-Meteo response error: " + response.code()));
                }
            }
            @Override public void onFailure(Call<OpenMeteoResponse> call, Throwable t) { callback.onFailure(null, t); }
        });
    }

    private OneCallResponse convert(OpenMeteoResponse o) {
        OneCallResponse out = new OneCallResponse();
        out.current = new OneCallResponse.Current();
        if (o.current != null) {
            out.current.temp = o.current.temperature;
            out.current.feelsLike = o.current.apparentTemperature;
            out.current.humidity = o.current.humidity;
            out.current.windSpeed = o.current.windSpeed;
            out.current.uvi = o.current.uvIndex;
            out.current.weather = weatherList(o.current.weatherCode);
        }
        out.hourly = new ArrayList<>();
        if (o.hourly != null && o.hourly.time != null) {
            int n = Math.min(o.hourly.time.size(), 48);
            for (int i = 0; i < n; i++) {
                OneCallResponse.Hourly h = new OneCallResponse.Hourly();
                h.dt = parseIso(o.hourly.time.get(i));
                h.temp = value(o.hourly.temperature, i, 0);
                h.pop = valueInt(o.hourly.precipitationProbability, i, 0) / 100.0;
                h.weather = weatherList(valueInt(o.hourly.weatherCode, i, 0));
                out.hourly.add(h);
            }
        }
        out.daily = new ArrayList<>();
        if (o.daily != null && o.daily.time != null) {
            int n = Math.min(7, o.daily.time.size());
            for (int i = 0; i < n; i++) {
                OneCallResponse.Daily d = new OneCallResponse.Daily();
                d.dt = parseIsoDate(o.daily.time.get(i));
                d.temp = new OneCallResponse.Temp();
                d.temp.min = value(o.daily.minTemperature, i, 0);
                d.temp.max = value(o.daily.maxTemperature, i, 0);
                d.temp.day = (d.temp.min + d.temp.max) / 2.0;
                d.pop = valueInt(o.daily.precipitationProbability, i, 0) / 100.0;
                d.rain = valueNullable(o.daily.precipitation, i);
                d.uvi = value(o.daily.uvIndex, i, 0);
                d.windSpeed = value(o.daily.windSpeed, i, 0);
                d.weather = weatherList(valueInt(o.daily.weatherCode, i, 0));
                out.daily.add(d);
                if (i == 0) {
                    out.current.sunrise = parseIso(o.daily.sunrise != null && !o.daily.sunrise.isEmpty() ? o.daily.sunrise.get(0) : null);
                    out.current.sunset = parseIso(o.daily.sunset != null && !o.daily.sunset.isEmpty() ? o.daily.sunset.get(0) : null);
                }
            }
        }
        out.alerts = new ArrayList<>();
        if (o.daily != null && o.daily.time != null) {
            for (int i = 0; i < Math.min(7, o.daily.time.size()); i++) {
                int code = valueInt(o.daily.weatherCode, i, 0);
                double rain = value(o.daily.precipitation, i, 0);
                int pop = valueInt(o.daily.precipitationProbability, i, 0);
                double max = value(o.daily.maxTemperature, i, 0);
                double min = value(o.daily.minTemperature, i, 0);
                if (pop >= 70 && rain >= 10) addAlert(out, "Heavy rain warning", "High probability of significant rain.");
                if ((code >= 95 && code <= 99)) addAlert(out, "Storm / thunderstorm warning", "Thunderstorm conditions are forecast.");
                if (max >= 40 || min <= 5) addAlert(out, "Extreme temperature warning", "Temperature may reach an extreme level.");
            }
        }
        return out;
    }

    private static void addAlert(OneCallResponse o, String event, String description) {
        for (OneCallResponse.Alert a : o.alerts) if (event.equals(a.event)) return;
        OneCallResponse.Alert a = new OneCallResponse.Alert(); a.event = event; a.description = description; o.alerts.add(a);
    }
    private static List<OneCallResponse.Weather> weatherList(int code) {
        List<OneCallResponse.Weather> l = new ArrayList<>(); OneCallResponse.Weather w = new OneCallResponse.Weather();
        w.id = code; w.main = main(code); w.description = description(code); l.add(w); return l;
    }
    private static String main(int c) { if(c==0)return "Clear"; if(c<=3)return "Clouds"; if(c<=48)return "Fog"; if(c<=67)return "Rain"; if(c<=77)return "Snow"; if(c<=82)return "Rain showers"; return "Thunderstorm"; }
    private static String description(int c) { if(c==0)return "clear sky"; if(c==1)return "mainly clear"; if(c==2)return "partly cloudy"; if(c==3)return "overcast"; if(c<=48)return "foggy"; if(c<=57)return "drizzle"; if(c<=67)return "rain"; if(c<=77)return "snow"; if(c<=82)return "rain showers"; return "thunderstorm"; }
    private static double value(List<Double> l,int i,double d){return l!=null&&i<l.size()&&l.get(i)!=null?l.get(i):d;}
    private static int valueInt(List<Integer> l,int i,int d){return l!=null&&i<l.size()&&l.get(i)!=null?l.get(i):d;}
    private static Double valueNullable(List<Double> l,int i){return l!=null&&i<l.size()?l.get(i):null;}
    private static long parseIso(String s){ if(s==null)return 0; try { SimpleDateFormat f=new SimpleDateFormat("yyyy-MM-dd'T'HH:mm",Locale.US); f.setTimeZone(TimeZone.getDefault()); Date d=f.parse(s); return d==null?0:d.getTime()/1000L; }catch(Exception e){return 0;} }
    private static long parseIsoDate(String s){ if(s==null)return 0; try { SimpleDateFormat f=new SimpleDateFormat("yyyy-MM-dd",Locale.US); f.setTimeZone(TimeZone.getDefault()); Date d=f.parse(s); return d==null?0:d.getTime()/1000L; }catch(ParseException e){return 0;} }
}
