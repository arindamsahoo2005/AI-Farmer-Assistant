package com.arindam.aifarmerassistant.notifications;

import android.Manifest;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;

import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;

import com.arindam.aifarmerassistant.DiseaseActivity;
import com.arindam.aifarmerassistant.MandiActivity;
import com.arindam.aifarmerassistant.NotificationCenterActivity;
import com.arindam.aifarmerassistant.R;
import com.arindam.aifarmerassistant.TaskReminderActivity;
import com.arindam.aifarmerassistant.WeatherActivity;
import com.arindam.aifarmerassistant.schemes.GovernmentSchemesActivity;

public final class NotificationManagerHelper {

    public static final String CHANNEL_WEATHER = "weather_forecast";
    public static final String CHANNEL_GOVERNMENT = "government_agriculture";
    public static final String CHANNEL_GENERAL = "general_updates";
    public static final String CHANNEL_REMINDERS = "farm_reminders";

    private NotificationManagerHelper() {}

    public static void createChannels(Context context) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) return;

        NotificationManager nm = context.getSystemService(NotificationManager.class);
        if (nm == null) return;

        // The previous project version created these channels with lower
        // importance/visibility. Android does not reliably upgrade an
        // existing channel's importance, so migrate it once to guarantee
        // lock-screen + notification-center visibility.
        final String migrationKey = "notification_channel_schema";
        if (context.getSharedPreferences("notification_settings", Context.MODE_PRIVATE)
                .getInt(migrationKey, 0) < 3) {
            nm.deleteNotificationChannel(CHANNEL_WEATHER);
            nm.deleteNotificationChannel(CHANNEL_GOVERNMENT);
            nm.deleteNotificationChannel(CHANNEL_GENERAL);
            nm.deleteNotificationChannel(CHANNEL_REMINDERS);

            context.getSharedPreferences("notification_settings", Context.MODE_PRIVATE)
                    .edit()
                    .putInt(migrationKey, 3)
                    .apply();
        }

        NotificationChannel weather = new NotificationChannel(
                CHANNEL_WEATHER,
                "Weather Forecast & Alerts",
                NotificationManager.IMPORTANCE_HIGH
        );
        weather.setDescription("Daily forecasts, rain, storm and extreme-weather alerts.");
        weather.setLockscreenVisibility(Notification.VISIBILITY_PUBLIC);
        weather.enableVibration(true);
        weather.setShowBadge(true);

        NotificationChannel government = new NotificationChannel(
                CHANNEL_GOVERNMENT,
                "Government Agriculture Updates",
                NotificationManager.IMPORTANCE_HIGH
        );
        government.setDescription("Government agriculture scheme updates and important farmer information.");
        government.setLockscreenVisibility(Notification.VISIBILITY_PUBLIC);
        government.enableVibration(true);
        government.setShowBadge(true);

        NotificationChannel general = new NotificationChannel(
                CHANNEL_GENERAL,
                "General Farm Updates",
                NotificationManager.IMPORTANCE_HIGH
        );
        general.setDescription("General farming information and market updates. Important updates are shown on the lock screen and notification center.");
        general.setLockscreenVisibility(Notification.VISIBILITY_PUBLIC);
        general.setShowBadge(true);

        NotificationChannel reminders = new NotificationChannel(
                CHANNEL_REMINDERS,
                "Farm Reminders",
                NotificationManager.IMPORTANCE_HIGH
        );
        reminders.setDescription("Time-sensitive farm task reminders.");
        reminders.setLockscreenVisibility(Notification.VISIBILITY_PUBLIC);
        reminders.enableVibration(true);
        reminders.setShowBadge(true);

        nm.createNotificationChannel(weather);
        nm.createNotificationChannel(government);
        nm.createNotificationChannel(general);
        nm.createNotificationChannel(reminders);
    }

    public static void show(
            Context context,
            int id,
            String channel,
            String title,
            String text,
            boolean weather
    ) {
        show(
                context,
                id,
                channel,
                title,
                text,
                weather ? "weather" : "government"
        );
    }

    public static void show(
            Context context,
            int id,
            String channel,
            String title,
            String text,
            String target
    ) {
        /*
         * Always create the channels and save to the app's Notification Center.
         * Even if Android 13+ notification permission is denied, the event must
         * not disappear from the app's own notification history.
         */
        createChannels(context);
        NotificationStore.add(context, title, text, target);

        if (Build.VERSION.SDK_INT >= 33
                && context.checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS)
                != PackageManager.PERMISSION_GRANTED) {
            return;
        }

        Class<?> targetClass = GovernmentSchemesActivity.class;

        if ("weather".equals(target)) {
            targetClass = WeatherActivity.class;
        } else if ("notifications".equals(target)) {
            targetClass = NotificationCenterActivity.class;
        } else if ("farm".equals(target) || "reminder".equals(target)) {
            targetClass = TaskReminderActivity.class;
        } else if ("mandi".equals(target)) {
            targetClass = MandiActivity.class;
        } else if ("disease".equals(target)) {
            targetClass = DiseaseActivity.class;
        }

        Intent intent = new Intent(context, targetClass);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);

        PendingIntent pi = PendingIntent.getActivity(
                context,
                id,
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );

        boolean isHighPriority =
                CHANNEL_WEATHER.equals(channel)
                        || CHANNEL_GOVERNMENT.equals(channel)
                        || CHANNEL_REMINDERS.equals(channel)
                        || CHANNEL_GENERAL.equals(channel);

        NotificationCompat.Builder builder =
                new NotificationCompat.Builder(context, channel)
                        .setSmallIcon(R.drawable.ic_notification)
                        .setContentTitle(title)
                        .setContentText(text)
                        .setStyle(new NotificationCompat.BigTextStyle().bigText(text))
                        .setPriority(
                                isHighPriority
                                        ? NotificationCompat.PRIORITY_HIGH
                                        : NotificationCompat.PRIORITY_DEFAULT
                        )
                        .setCategory(
                                CHANNEL_WEATHER.equals(channel)
                                        ? NotificationCompat.CATEGORY_ALARM
                                        : NotificationCompat.CATEGORY_EVENT
                        )
                        .setVisibility(NotificationCompat.VISIBILITY_PUBLIC)
                        .setDefaults(NotificationCompat.DEFAULT_ALL)
                        .setAutoCancel(true)
                        .setOnlyAlertOnce(false)
                        .setContentIntent(pi);

        NotificationManagerCompat.from(context).notify(id, builder.build());
    }
}
