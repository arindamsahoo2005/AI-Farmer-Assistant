package com.arindam.aifarmerassistant.notifications;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;

import com.arindam.aifarmerassistant.BuildConfig;
import com.arindam.aifarmerassistant.Mandi;
import com.arindam.aifarmerassistant.repository.MandiRepository;
import com.arindam.aifarmerassistant.schemes.GovernmentScheme;
import com.arindam.aifarmerassistant.schemes.SchemeRepository;
import com.arindam.aifarmerassistant.weather.ForecastResponse;
import com.arindam.aifarmerassistant.weather.OneCallResponse;
import com.arindam.aifarmerassistant.weather.WeatherService;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Receives the daily background alarms.
 *
 * Network work uses goAsync() so Android keeps the BroadcastReceiver process
 * alive long enough for Retrofit to finish. This is important when the phone
 * is locked and the app is not open.
 */
public class NotificationReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        NotificationManagerHelper.createChannels(context);

        if (Intent.ACTION_BOOT_COMPLETED.equals(intent.getAction())
                || Intent.ACTION_TIME_CHANGED.equals(intent.getAction())
                || Intent.ACTION_TIMEZONE_CHANGED.equals(intent.getAction())
                || Intent.ACTION_MY_PACKAGE_REPLACED.equals(intent.getAction())) {

            NotificationScheduler.schedule(context);
            NetworkNotificationScheduler.schedule(context, 0L);
            return;
        }

        String type = intent.getStringExtra("notification_type");
        if (type == null) {
            type = NotificationScheduler.TYPE_GOVERNMENT;
        }

        if (NotificationScheduler.TYPE_WEATHER.equals(type)) {
            sendWeather(context);
        } else if (NotificationScheduler.TYPE_FARM.equals(type)) {
            sendFarmCare(context);
            NotificationScheduler.scheduleNext(context, type);
        } else if (NotificationScheduler.TYPE_GOVERNMENT.equals(type)) {
            sendGovernment(context);
            NotificationScheduler.scheduleNext(context, type);
        } else if (NotificationScheduler.TYPE_MANDI.equals(type)) {
            sendMandi(context);
        }
    }

    private void sendWeather(Context c) {
        if (!NotificationPrefs.weatherEnabled(c)) {
            NotificationScheduler.scheduleNext(c, NotificationScheduler.TYPE_WEATHER);
            return;
        }

        SharedPreferences p =
                c.getSharedPreferences("weather_location", Context.MODE_PRIVATE);

        if (!p.contains("lat") || !p.contains("lon")) {
            // A location is intentionally required for local weather.
            // The Weather screen saves it after the user grants location access.
            NotificationScheduler.scheduleNext(c, NotificationScheduler.TYPE_WEATHER);
            return;
        }

        double lat = Double.longBitsToDouble(p.getLong("lat", 0));
        double lon = Double.longBitsToDouble(p.getLong("lon", 0));

        final BroadcastReceiver.PendingResult pending = goAsync();

        new WeatherService().getOneCall(
                lat,
                lon,
                new Callback<OneCallResponse>() {
                    @Override
                    public void onResponse(
                            Call<OneCallResponse> call,
                            Response<OneCallResponse> response
                    ) {
                        if (response.isSuccessful()
                                && response.body() != null
                                && response.body().current != null) {

                            deliverWeather(c, response.body());
                            pending.finish();
                            NotificationScheduler.scheduleNext(
                                    c,
                                    NotificationScheduler.TYPE_WEATHER
                            );
                            return;
                        }

                        loadOpenMeteoFallback(c, lat, lon, pending);
                    }

                    @Override
                    public void onFailure(
                            Call<OneCallResponse> call,
                            Throwable t
                    ) {
                        loadOpenMeteoFallback(c, lat, lon, pending);
                    }
                }
        );
    }

    private void loadOpenMeteoFallback(
            Context c,
            double lat,
            double lon,
            BroadcastReceiver.PendingResult pending
    ) {
        new WeatherService().getOpenMeteo(
                lat,
                lon,
                new Callback<OneCallResponse>() {
                    @Override
                    public void onResponse(
                            Call<OneCallResponse> call,
                            Response<OneCallResponse> response
                    ) {
                        if (response.isSuccessful()
                                && response.body() != null
                                && response.body().current != null) {

                            deliverWeather(c, response.body());
                        } else {
                            sendLegacyWeather(c, lat, lon, pending);
                            return;
                        }

                        pending.finish();
                        NotificationScheduler.scheduleNext(
                                c,
                                NotificationScheduler.TYPE_WEATHER
                        );
                    }

                    @Override
                    public void onFailure(
                            Call<OneCallResponse> call,
                            Throwable t
                    ) {
                        sendLegacyWeather(c, lat, lon, pending);
                    }
                }
        );
    }

    private void deliverWeather(Context c, OneCallResponse d) {
        OneCallResponse.Current current = d.current;

        String condition =
                current.weather != null && !current.weather.isEmpty()
                        ? current.weather.get(0).description
                        : "weather update";

        StringBuilder text = new StringBuilder()
                .append("Current: ")
                .append(Math.round(current.temp))
                .append("°C • ")
                .append(condition)
                .append(" • Humidity ")
                .append(current.humidity)
                .append("%");

        if (d.daily != null && !d.daily.isEmpty()) {
            int tomorrowIndex = Math.min(1, d.daily.size() - 1);
            OneCallResponse.Daily tomorrow = d.daily.get(tomorrowIndex);

            text.append(" • Rain chance ")
                    .append(Math.round(tomorrow.pop * 100))
                    .append("%");

            if (tomorrow.temp != null) {
                text.append(" • ")
                        .append(Math.round(tomorrow.temp.min))
                        .append("–")
                        .append(Math.round(tomorrow.temp.max))
                        .append("°C");
            }
        }

        NotificationManagerHelper.show(
                c,
                8101,
                NotificationManagerHelper.CHANNEL_WEATHER,
                "🌦 Weather Forecast",
                text.toString(),
                "weather"
        );

        sendWeatherAlerts(c, d);
    }

    private void sendLegacyWeather(Context c, double lat, double lon, BroadcastReceiver.PendingResult pending) {
        new WeatherService().getForecast(
                lat,
                lon,
                new Callback<ForecastResponse>() {
                    @Override
                    public void onResponse(
                            Call<ForecastResponse> call,
                            Response<ForecastResponse> response
                    ) {
                        if (!response.isSuccessful()
                                || response.body() == null
                                || response.body().list == null
                                || response.body().list.isEmpty()) {
                            pending.finish();
                            NotificationScheduler.scheduleNext(
                                    c,
                                    NotificationScheduler.TYPE_WEATHER
                            );
                            return;
                        }

                        ForecastResponse.Item x = response.body().list.get(0);

                        String condition =
                                x.weather != null && !x.weather.isEmpty()
                                        ? x.weather.get(0).description
                                        : "weather update";

                        NotificationManagerHelper.show(
                                c,
                                8101,
                                NotificationManagerHelper.CHANNEL_WEATHER,
                                "🌦 Weather Forecast",
                                Math.round(x.main.temp)
                                        + "°C • "
                                        + condition
                                        + " • Forecast available in the app.",
                                "weather"
                        );
                        pending.finish();
                        NotificationScheduler.scheduleNext(
                                c,
                                NotificationScheduler.TYPE_WEATHER
                        );
                    }

                    @Override
                    public void onFailure(
                            Call<ForecastResponse> call,
                            Throwable t
                    ) {
                        pending.finish();
                        NotificationScheduler.scheduleNext(
                                c,
                                NotificationScheduler.TYPE_WEATHER
                        );
                    }
                }
        );
    }

    private void sendWeatherAlerts(Context c, OneCallResponse d) {
        if (d.daily == null) return;

        for (int i = 0; i < Math.min(3, d.daily.size()); i++) {
            OneCallResponse.Daily x = d.daily.get(i);

            String main =
                    x.weather != null && !x.weather.isEmpty()
                            ? x.weather.get(0).main
                            : "";

            if (NotificationPrefs.rainEnabled(c)
                    && x.pop >= 0.65
                    && x.rain != null
                    && x.rain > 10) {

                notifyOnce(
                        c,
                        8300 + i,
                        "🌧 Heavy Rain Warning",
                        "Heavy rain is likely. Avoid spraying pesticides and check field drainage.",
                        "weather"
                );
            }

            if (NotificationPrefs.stormEnabled(c)
                    && x.weather != null
                    && !x.weather.isEmpty()
                    && x.weather.get(0).id >= 200
                    && x.weather.get(0).id < 300) {

                notifyOnce(
                        c,
                        8310 + i,
                        "🌪 Storm / Thunderstorm Warning",
                        "Thunderstorm conditions are possible. Secure equipment and avoid exposed field work.",
                        "weather"
                );
            }

            if (NotificationPrefs.extremeEnabled(c)
                    && x.temp != null
                    && (x.temp.max >= 38 || x.temp.min <= 5)) {

                notifyOnce(
                        c,
                        8320 + i,
                        "🌡 Extreme Temperature Warning",
                        "Temperature may become stressful for crops. Adjust irrigation and field work.",
                        "weather"
                );
            }

            if (NotificationPrefs.diseaseEnabled(c)
                    && (x.humidity >= 82 || x.pop >= 0.75)) {

                notifyOnce(
                        c,
                        8330 + i,
                        "🐛 Crop Disease Risk",
                        "Wet/humid conditions can increase fungal disease risk. Inspect leaves before spraying.",
                        "weather"
                );
            }
        }

        if (d.alerts != null) {
            for (int i = 0; i < d.alerts.size(); i++) {
                OneCallResponse.Alert alert = d.alerts.get(i);

                notifyOnce(
                        c,
                        8350 + i,
                        "🚨 Official Weather Alert",
                        alert.event == null
                                ? "Severe weather alert in your area."
                                : alert.event,
                        "weather"
                );
            }
        }
    }

    private void sendFarmCare(Context c) {
        if (!NotificationPrefs.farmEnabled(c)) return;

        StringBuilder text = new StringBuilder();

        if (NotificationPrefs.irrigationEnabled(c)) {
            text.append("💧 Check soil moisture and irrigate only if rain is not expected.\n");
        }

        if (NotificationPrefs.fertilizerEnabled(c)) {
            text.append("🌱 Review crop stage before fertilizer application; avoid applying before heavy rain.\n");
        }

        if (NotificationPrefs.pestEnabled(c)) {
            text.append("🐛 Inspect leaves and stems for pests before the day's field work.\n");
        }

        if (NotificationPrefs.harvestEnabled(c)) {
            text.append("🌾 Check mature crops and your crop calendar for harvest readiness.\n");
        }

        List<TaskReminderStore.Task> tasks = TaskReminderStore.all(c);
        int added = 0;

        for (TaskReminderStore.Task t : tasks) {
            if (t.when > System.currentTimeMillis()
                    && t.when < System.currentTimeMillis() + 86400000L
                    && added < 3) {

                text.append("📅 ")
                        .append(t.title)
                        .append(" is due today.\n");

                added++;
            }
        }

        if (text.length() > 0) {
            NotificationManagerHelper.show(
                    c,
                    8400,
                    NotificationManagerHelper.CHANNEL_GENERAL,
                    "🌾 Farm Care Reminder",
                    text.toString().trim(),
                    "farm"
            );
        }
    }

    private void sendGovernment(Context c) {
        if (!NotificationPrefs.governmentEnabled(c)) return;

        List<GovernmentScheme> list =
                new SchemeRepository().getSchemes();

        if (list == null || list.isEmpty()) return;

        int next =
                (NotificationPrefs.lastScheme(c) + 1) % list.size();

        GovernmentScheme scheme = list.get(next);

        NotificationPrefs.setLastScheme(c, next);

        String text =
                scheme.getBenefit()
                        + " Tap to view eligibility and application information.";

        NotificationManagerHelper.show(
                c,
                8200 + next,
                NotificationManagerHelper.CHANNEL_GOVERNMENT,
                "🇮🇳 Government Scheme Update: " + scheme.getName(),
                text,
                "government"
        );
    }

    private void sendMandi(Context c) {
        if (!NotificationPrefs.mandiEnabled(c)
                || BuildConfig.DATA_GOV_API_KEY == null
                || BuildConfig.DATA_GOV_API_KEY.trim().isEmpty()) {

            NotificationScheduler.scheduleNext(
                    c,
                    NotificationScheduler.TYPE_MANDI
            );
            return;
        }

        final BroadcastReceiver.PendingResult pending = goAsync();

        new MandiRepository().fetchMandis(
                "Rice",
                new MandiRepository.RepositoryCallback() {
                    @Override
                    public void onSuccess(List<Mandi> list) {
                        if (list != null && !list.isEmpty()) {
                            Mandi m = list.get(0);

                            String text =
                                    "Rice modal price: ₹"
                                            + Math.round(m.getCropPrice())
                                            + ". Market: "
                                            + m.getMandiName()
                                            + ", "
                                            + m.getState()
                                            + ".";

                            NotificationManagerHelper.show(
                                    c,
                                    8500,
                                    NotificationManagerHelper.CHANNEL_GENERAL,
                                    "💰 Mandi Price Update",
                                    text,
                                    "mandi"
                            );
                        }

                        pending.finish();
                        NotificationScheduler.scheduleNext(
                                c,
                                NotificationScheduler.TYPE_MANDI
                        );
                    }

                    @Override
                    public void onFailure(String message) {
                        pending.finish();
                        NotificationScheduler.scheduleNext(
                                c,
                                NotificationScheduler.TYPE_MANDI
                        );
                    }
                }
        );
    }

    private void notifyOnce(
            Context c,
            int id,
            String title,
            String text,
            String target
    ) {
        NotificationManagerHelper.show(
                c,
                id,
                NotificationManagerHelper.CHANNEL_WEATHER,
                title,
                text,
                target
        );
    }
}
