package com.arindam.aifarmerassistant.notifications;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;

import java.util.Calendar;

/**
 * Daily automatic notifications.
 *
 * Weather: 07:30
 * Farm care: 09:00
 * Government schemes: 12:00
 * Mandi: 18:00
 *
 * Exact alarms are used when Android allows them; otherwise the scheduler
 * falls back to an idle-safe alarm so notifications still work while the
 * phone is locked/dozing.
 */
public final class NotificationScheduler {

    private static final int WEATHER_REQUEST = 8801;
    private static final int FARM_REQUEST = 8803;
    private static final int GOVERNMENT_REQUEST = 8802;
    private static final int MANDI_REQUEST = 8804;

    private static final String EXTRA_TYPE = "notification_type";

    public static final String TYPE_WEATHER = "weather";
    public static final String TYPE_FARM = "farm_care";
    public static final String TYPE_GOVERNMENT = "government";
    public static final String TYPE_MANDI = "mandi";

    private NotificationScheduler() {}

    public static void schedule(Context c) {
        NotificationManagerHelper.createChannels(c);

        scheduleOne(c, TYPE_WEATHER, WEATHER_REQUEST, 7, 30);
        scheduleOne(c, TYPE_FARM, FARM_REQUEST, 9, 0);
        scheduleOne(c, TYPE_GOVERNMENT, GOVERNMENT_REQUEST, 12, 0);
        scheduleOne(c, TYPE_MANDI, MANDI_REQUEST, 18, 0);
    }

    private static void scheduleOne(
            Context c,
            String type,
            int request,
            int hour,
            int minute
    ) {
        AlarmManager am =
                (AlarmManager) c.getSystemService(Context.ALARM_SERVICE);

        if (am == null) return;

        Intent intent = new Intent(c, NotificationReceiver.class)
                .putExtra(EXTRA_TYPE, type);

        PendingIntent pi = PendingIntent.getBroadcast(
                c,
                request,
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );

        Calendar next = Calendar.getInstance();
        next.set(Calendar.HOUR_OF_DAY, hour);
        next.set(Calendar.MINUTE, minute);
        next.set(Calendar.SECOND, 0);
        next.set(Calendar.MILLISECOND, 0);

        if (next.getTimeInMillis() <= System.currentTimeMillis()) {
            next.add(Calendar.DAY_OF_YEAR, 1);
        }

        am.cancel(pi);

        long trigger = next.getTimeInMillis();

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S
                && am.canScheduleExactAlarms()) {
            am.setExactAndAllowWhileIdle(
                    AlarmManager.RTC_WAKEUP,
                    trigger,
                    pi
            );
        } else if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            am.setAndAllowWhileIdle(
                    AlarmManager.RTC_WAKEUP,
                    trigger,
                    pi
            );
        } else {
            am.set(AlarmManager.RTC_WAKEUP, trigger, pi);
        }
    }

    public static void scheduleNext(Context c, String type) {
        if (TYPE_WEATHER.equals(type)) {
            scheduleOne(c, type, WEATHER_REQUEST, 7, 30);
        } else if (TYPE_FARM.equals(type)) {
            scheduleOne(c, type, FARM_REQUEST, 9, 0);
        } else if (TYPE_GOVERNMENT.equals(type)) {
            scheduleOne(c, type, GOVERNMENT_REQUEST, 12, 0);
        } else if (TYPE_MANDI.equals(type)) {
            scheduleOne(c, type, MANDI_REQUEST, 18, 0);
        }
    }

    public static void cancel(Context c) {
        AlarmManager am =
                (AlarmManager) c.getSystemService(Context.ALARM_SERVICE);

        if (am == null) return;

        cancelOne(c, am, WEATHER_REQUEST, TYPE_WEATHER);
        cancelOne(c, am, FARM_REQUEST, TYPE_FARM);
        cancelOne(c, am, GOVERNMENT_REQUEST, TYPE_GOVERNMENT);
        cancelOne(c, am, MANDI_REQUEST, TYPE_MANDI);
    }

    private static void cancelOne(
            Context c,
            AlarmManager am,
            int request,
            String type
    ) {
        Intent intent = new Intent(c, NotificationReceiver.class)
                .putExtra(EXTRA_TYPE, type);

        PendingIntent pi = PendingIntent.getBroadcast(
                c,
                request,
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );

        am.cancel(pi);
    }
}
