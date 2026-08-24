package com.arindam.aifarmerassistant;

import android.Manifest;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.core.content.ContextCompat;

import com.arindam.aifarmerassistant.location.LocationHelper;
import com.arindam.aifarmerassistant.weather.OneCallResponse;
import com.arindam.aifarmerassistant.weather.WeatherResponse;
import com.arindam.aifarmerassistant.weather.WeatherService;
import com.google.android.gms.common.api.ResolvableApiException;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.location.SettingsClient;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class WeatherActivity extends BaseActivity {
    private TextView txtCity, txtTemperature, txtHumidity, txtWindSpeed, txtCondition,
            txtSunrise, txtSunset, txtDate, txtFeelsLike, txtRainProbability, txtUv,
            txtWeatherAlerts, txtAiAdvice;
    private LinearLayout forecastContainer, hourlyContainer;
    private Button btnRefresh;
    private WeatherService weatherService;
    private ImageView imgWeatherIcon;

    private final ActivityResultLauncher<String> locationPermissionLauncher =
            registerForActivityResult(new ActivityResultContracts.RequestPermission(), isGranted -> {
                if (isGranted) getCurrentLocation();
                else Toast.makeText(this, getString(R.string.location_permission_denied), Toast.LENGTH_SHORT).show();
            });

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_weather);
        imgWeatherIcon = findViewById(R.id.imgWeatherIcon);
        txtDate = findViewById(R.id.txtDate);
        txtCity = findViewById(R.id.txtCity);
        txtTemperature = findViewById(R.id.txtTemperature);
        txtFeelsLike = findViewById(R.id.txtFeelsLike);
        txtHumidity = findViewById(R.id.txtHumidity);
        txtWindSpeed = findViewById(R.id.txtWindSpeed);
        txtCondition = findViewById(R.id.txtCondition);
        txtRainProbability = findViewById(R.id.txtRainProbability);
        txtUv = findViewById(R.id.txtUv);
        txtSunrise = findViewById(R.id.txtSunrise);
        txtSunset = findViewById(R.id.txtSunset);
        txtWeatherAlerts = findViewById(R.id.txtWeatherAlerts);
        txtAiAdvice = findViewById(R.id.txtAiAdvice);
        forecastContainer = findViewById(R.id.forecastContainer);
        hourlyContainer = findViewById(R.id.hourlyContainer);
        btnRefresh = findViewById(R.id.btnRefresh);
        weatherService = new WeatherService();
        txtDate.setText(new SimpleDateFormat("EEEE, dd MMMM yyyy", Locale.getDefault()).format(new Date()));
        btnRefresh.setOnClickListener(v -> checkLocationPermission());
        checkLocationPermission();
    }

    private void checkLocationPermission() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            locationPermissionLauncher.launch(Manifest.permission.ACCESS_FINE_LOCATION);
            return;
        }
        requestLocationServices();
    }

    private void requestLocationServices() {
        LocationRequest request = LocationRequest.create();
        request.setPriority(LocationRequest.PRIORITY_HIGH_ACCURACY);
        request.setInterval(10000);
        request.setFastestInterval(5000);
        LocationSettingsRequest settingsRequest = new LocationSettingsRequest.Builder()
                .addLocationRequest(request).setAlwaysShow(true).build();
        SettingsClient client = LocationServices.getSettingsClient(this);
        client.checkLocationSettings(settingsRequest)
                .addOnSuccessListener(r -> getCurrentLocation())
                .addOnFailureListener(e -> {
                    if (e instanceof ResolvableApiException) {
                        try { ((ResolvableApiException)e).startResolutionForResult(this, 4001); }
                        catch (IntentSender.SendIntentException ignored) { }
                    } else Toast.makeText(this, "Please turn on Location to get local weather.", Toast.LENGTH_LONG).show();
                });
    }

    @Override protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 4001 && resultCode == RESULT_OK) getCurrentLocation();
    }

    private void getCurrentLocation() {
        new LocationHelper(this).getCurrentLocation(new LocationHelper.LocationCallback() {
            @Override public void onLocationReceived(double latitude, double longitude) {
                getSharedPreferences("weather_location", MODE_PRIVATE).edit()
                        .putLong("lat", Double.doubleToLongBits(latitude))
                        .putLong("lon", Double.doubleToLongBits(longitude)).apply();

                // Once a location is known, background weather forecasts and
                // weather-risk alerts can run automatically even when the
                // app is closed and the phone is locked.
                com.arindam.aifarmerassistant.notifications.NotificationManagerHelper.createChannels(WeatherActivity.this);
                com.arindam.aifarmerassistant.notifications.NotificationScheduler.schedule(WeatherActivity.this);

                loadWeather(latitude, longitude);
            }
            @Override public void onFailure(String message) { Toast.makeText(WeatherActivity.this, message, Toast.LENGTH_SHORT).show(); }
        });
    }

    private void loadWeather(double latitude, double longitude) {
        setLoading(true);
        weatherService.getOneCall(latitude, longitude, new Callback<OneCallResponse>() {
            @Override public void onResponse(Call<OneCallResponse> call, Response<OneCallResponse> response) {
                if (response.isSuccessful() && response.body() != null && response.body().current != null) {
                    OneCallResponse data = response.body();
                    updateFromOneCall(data);
                    loadCityName(latitude, longitude, data);
                } else {
                    loadOpenMeteoWeather(latitude, longitude);
                }
            }
            @Override public void onFailure(Call<OneCallResponse> call, Throwable t) { loadOpenMeteoWeather(latitude, longitude); }
        });
    }

    private void loadOpenMeteoWeather(double latitude, double longitude) {
        weatherService.getOpenMeteo(latitude, longitude, new Callback<OneCallResponse>() {
            @Override public void onResponse(Call<OneCallResponse> call, Response<OneCallResponse> response) {
                if (response.isSuccessful() && response.body() != null && response.body().current != null) {
                    updateFromOneCall(response.body());
                    loadCityName(latitude, longitude, response.body());
                } else {
                    loadLegacyWeather(latitude, longitude);
                }
            }
            @Override public void onFailure(Call<OneCallResponse> call, Throwable t) {
                loadLegacyWeather(latitude, longitude);
            }
        });
    }

    private void loadCityName(double lat, double lon, OneCallResponse data) {
        weatherService.getCurrentWeather(lat, lon, new Callback<WeatherResponse>() {
            @Override public void onResponse(Call<WeatherResponse> c, Response<WeatherResponse> r) {
                if (r.isSuccessful() && r.body() != null) txtCity.setText(getString(R.string.city_label) + " " + r.body().getCityName());
            }
            @Override public void onFailure(Call<WeatherResponse> c, Throwable t) { txtCity.setText(getString(R.string.weather_local_area)); }
        });
    }

    private void loadLegacyWeather(double lat, double lon) {
        weatherService.getCurrentWeather(lat, lon, new Callback<WeatherResponse>() {
            @Override public void onResponse(Call<WeatherResponse> c, Response<WeatherResponse> r) {
                if (r.isSuccessful() && r.body() != null) {
                    WeatherResponse w = r.body();
                    txtCity.setText(getString(R.string.city_label) + " " + w.getCityName());
                    txtTemperature.setText("🌡 " + getString(R.string.temperature) + " : " + Math.round(w.getTemperature()) + " °C");
                    txtFeelsLike.setText("🫠 " + getString(R.string.feels_like) + " : " + Math.round(w.getFeelsLike()) + " °C");
                    txtHumidity.setText("💧 " + getString(R.string.humidity) + " : " + w.getHumidity() + " %");
                    txtWindSpeed.setText("💨 " + getString(R.string.wind_speed) + " : " + String.format(Locale.getDefault(), "%.1f", w.getWindSpeed()) + " m/s");
                    txtCondition.setText("☁ " + getString(R.string.condition) + " : " + w.getCondition());
                    txtSunrise.setText("🌅 " + getString(R.string.sunrise) + " : " + w.getSunriseTime());
                    txtSunset.setText("🌇 " + getString(R.string.sunset) + " : " + w.getSunsetTime());
                    txtRainProbability.setText("🌧 " + getString(R.string.rain_probability) + " : " + getString(R.string.not_available));
                    txtUv.setText("☀ " + getString(R.string.uv_index) + " : " + getString(R.string.not_available));
                    txtWeatherAlerts.setText(getString(R.string.weather_advanced_fallback));
                    updateWeatherIcon(w.getCondition());
                    generateOfflineAdvice(w.getTemperature(), w.getHumidity(), w.getWindSpeed(), w.getCondition(), 0);
                } else showWeatherError();
                setLoading(false);
            }
            @Override public void onFailure(Call<WeatherResponse> c, Throwable t) { showWeatherError(); setLoading(false); }
        });
    }

    private void updateFromOneCall(OneCallResponse d) {
        OneCallResponse.Current c = d.current;
        String condition = c.weather != null && !c.weather.isEmpty() ? c.weather.get(0).description : "Unknown";
        txtTemperature.setText("🌡 " + getString(R.string.temperature) + " : " + Math.round(c.temp) + " °C");
        txtFeelsLike.setText("🫠 " + getString(R.string.feels_like) + " : " + Math.round(c.feelsLike) + " °C");
        txtHumidity.setText("💧 " + getString(R.string.humidity) + " : " + c.humidity + " %");
        txtWindSpeed.setText("💨 " + getString(R.string.wind_speed) + " : " + String.format(Locale.getDefault(), "%.1f", c.windSpeed) + " m/s");
        txtCondition.setText("☁ " + getString(R.string.condition) + " : " + condition);
        txtSunrise.setText("🌅 " + getString(R.string.sunrise) + " : " + formatTime(c.sunrise));
        txtSunset.setText("🌇 " + getString(R.string.sunset) + " : " + formatTime(c.sunset));
        txtUv.setText("☀ " + getString(R.string.uv_index) + " : " + String.format(Locale.getDefault(), "%.1f", c.uvi));
        updateWeatherIcon(condition);
        renderHourly(d.hourly);
        renderDaily(d.daily);
        buildAlerts(d);
        double rainChance = d.daily != null && !d.daily.isEmpty() ? d.daily.get(0).pop * 100 : 0;
        txtRainProbability.setText("🌧 " + getString(R.string.rain_probability) + " : " + Math.round(rainChance) + "%");
        generateOfflineAdvice(c.temp, c.humidity, c.windSpeed, condition, rainChance);
        if (d.alerts != null && !d.alerts.isEmpty()) {
            StringBuilder a = new StringBuilder("🚨 ").append(getString(R.string.official_weather_alerts)).append("\n");
            for (OneCallResponse.Alert x : d.alerts) a.append("• ").append(x.event == null ? "Weather alert" : x.event).append("\n");
            txtWeatherAlerts.setText(a.toString().trim());
        }
        setLoading(false);
    }

    private void renderDaily(java.util.List<OneCallResponse.Daily> list) {
        forecastContainer.removeAllViews();
        if (list == null || list.isEmpty()) return;
        int count = Math.min(7, list.size());
        for (int i=0;i<count;i++) {
            OneCallResponse.Daily d = list.get(i);
            String day = new SimpleDateFormat("EEE, dd MMM", Locale.getDefault()).format(new Date(d.dt*1000L));
            String condition = d.weather != null && !d.weather.isEmpty() ? d.weather.get(0).description : "—";
            TextView row = makeWeatherRow("📅 " + day + "   🌡 " + Math.round(d.temp.min) + "–" + Math.round(d.temp.max) + "°C   🌧 " + Math.round(d.pop*100) + "%\n   " + condition + "   💧 " + d.humidity + "%   ☀ " + String.format(Locale.getDefault(), "%.1f", d.uvi));
            forecastContainer.addView(row);
        }
    }

    private void renderHourly(java.util.List<OneCallResponse.Hourly> list) {
        hourlyContainer.removeAllViews();
        if (list == null || list.isEmpty()) return;
        int count = Math.min(24, list.size());
        for (int i=0;i<count;i++) {
            OneCallResponse.Hourly h=list.get(i);
            String time=new SimpleDateFormat("ha", Locale.getDefault()).format(new Date(h.dt*1000L));
            String condition=h.weather!=null&&!h.weather.isEmpty()?h.weather.get(0).description:"—";
            hourlyContainer.addView(makeWeatherRow("🕐 " + time + "   🌡 " + Math.round(h.temp) + "°C   🌧 " + Math.round(h.pop*100) + "%   " + condition));
        }
    }

    private void buildAlerts(OneCallResponse d) {
        StringBuilder a=new StringBuilder();
        if (d.daily != null) {
            for (int i=0;i<Math.min(3,d.daily.size());i++) {
                OneCallResponse.Daily x=d.daily.get(i);
                String condition=x.weather!=null&&!x.weather.isEmpty()?x.weather.get(0).main:"";
                if (x.pop >= .65 && x.rain != null && x.rain > 10) a.append("🌧 ").append(getString(R.string.heavy_rain_warning)).append("\n");
                if (condition.toLowerCase(Locale.ROOT).contains("thunder") || (x.weather!=null&&!x.weather.isEmpty()&&x.weather.get(0).id>=200&&x.weather.get(0).id<300)) a.append("🌪 ").append(getString(R.string.storm_warning)).append("\n");
                if (x.temp.max >= 38 || x.temp.min <= 5) a.append("🌡 ").append(getString(R.string.extreme_temperature_warning)).append("\n");
            }
        }
        if (a.length()==0) a.append("✅ ").append(getString(R.string.no_severe_alerts));
        txtWeatherAlerts.setText(a.toString().trim());
    }

    private TextView makeWeatherRow(String text) {
        TextView t=new TextView(this);
        t.setText(text); t.setTextSize(15); t.setTextColor(getColor(R.color.app_text_primary));
        t.setBackgroundColor(getColor(R.color.app_surface)); t.setPadding(16,14,16,14);
        LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        lp.setMargins(0,0,0,8); t.setLayoutParams(lp); return t;
    }

    private void generateOfflineAdvice(double temperature,int humidity,double wind,String condition,double rainChance){
        StringBuilder a=new StringBuilder();
        if(rainChance>=60){a.append("🌧 ").append(getString(R.string.rain_advice)).append("\n\n");}
        if(temperature>=35){a.append("🌡 ").append(getString(R.string.heat_advice)).append("\n\n");}
        if(humidity>=80){a.append("💧 ").append(getString(R.string.humidity_advice)).append("\n\n");}
        if(wind>=10){a.append("💨 ").append(getString(R.string.wind_advice)).append("\n\n");}
        if(condition.toLowerCase(Locale.ROOT).contains("rain")){a.append("🌱 ").append(getString(R.string.spray_advice)).append("\n\n");}
        if(a.length()==0)a.append("✅ ").append(getString(R.string.favorable_weather_advice));
        txtAiAdvice.setText(a.toString().trim());
    }

    private void setLoading(boolean loading){
        if(loading){txtCity.setText(getString(R.string.loading));txtAiAdvice.setText(getString(R.string.loading_weather_advice));}
    }
    private void showWeatherError(){Toast.makeText(this,getString(R.string.unable_to_load_weather),Toast.LENGTH_SHORT).show();}
    private String formatTime(long unix){return new SimpleDateFormat("hh:mm a",Locale.getDefault()).format(new Date(unix*1000L));}
    private void updateWeatherIcon(String condition){
        if(condition==null){imgWeatherIcon.setImageResource(R.drawable.ic_weather);return;}
        String c=condition.toLowerCase(Locale.ROOT);
        if(c.contains("clear"))imgWeatherIcon.setImageResource(R.drawable.ic_sunny);
        else if(c.contains("cloud"))imgWeatherIcon.setImageResource(R.drawable.ic_cloud);
        else if(c.contains("rain")||c.contains("drizzle"))imgWeatherIcon.setImageResource(R.drawable.ic_rain);
        else if(c.contains("thunder"))imgWeatherIcon.setImageResource(R.drawable.ic_storm);
        else if(c.contains("snow"))imgWeatherIcon.setImageResource(R.drawable.ic_snow);
        else if(c.contains("mist")||c.contains("fog")||c.contains("haze"))imgWeatherIcon.setImageResource(R.drawable.ic_fog);
        else imgWeatherIcon.setImageResource(R.drawable.ic_weather);
    }
}
