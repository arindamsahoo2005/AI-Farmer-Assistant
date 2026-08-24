package com.arindam.aifarmerassistant.notifications;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import java.util.Calendar;

/**
 * Background network refresh. At most one refresh is allowed per day to avoid
 * notification spam. The JobScheduler constraint requires a real network, so
 * a job missed while offline runs automatically when Wi-Fi/mobile data returns,
 * including while the phone is locked and the app UI is closed.
 */
public class NetworkNotificationJobService extends JobService {
    private static final String PREF = "notification_network_refresh";
    private static final String LAST_DAY = "last_day";

    @Override public boolean onStartJob(JobParameters params) {
        Calendar now = Calendar.getInstance();
        int day = now.get(Calendar.YEAR) * 1000 + now.get(Calendar.DAY_OF_YEAR);
        if (android.os.Build.VERSION.SDK_INT >= 33
                && checkSelfPermission(android.Manifest.permission.POST_NOTIFICATIONS)
                    != android.content.pm.PackageManager.PERMISSION_GRANTED) {
            NetworkNotificationScheduler.schedule(this, 60 * 60 * 1000L);
            jobFinished(params, false);
            return false;
        }
        android.content.SharedPreferences prefs = getSharedPreferences(PREF, MODE_PRIVATE);
        int last = prefs.getInt(LAST_DAY, -1);
        if (last != day) {
            prefs.edit().putInt(LAST_DAY, day).apply();
            if (NotificationPrefs.weatherEnabled(this)) send(NotificationScheduler.TYPE_WEATHER);
            if (NotificationPrefs.governmentEnabled(this)) send(NotificationScheduler.TYPE_GOVERNMENT);
            if (NotificationPrefs.mandiEnabled(this)) send(NotificationScheduler.TYPE_MANDI);
        }
        NetworkNotificationScheduler.schedule(this, 6 * 60 * 60 * 1000L);
        jobFinished(params, false);
        return false;
    }

    private void send(String type) {
        Intent i = new Intent(this, NotificationReceiver.class);
        i.putExtra("notification_type", type);
        i.putExtra("network_refresh", true);
        sendBroadcast(i);
    }

    @Override public boolean onStopJob(JobParameters params) {
        NetworkNotificationScheduler.schedule(this, 0L);
        return true;
    }
}
