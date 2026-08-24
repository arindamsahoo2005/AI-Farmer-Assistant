package com.arindam.aifarmerassistant.notifications;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;

/**
 * Persists a network-aware background refresh for weather/government/mandi updates.
 *
 * IMPORTANT: JobInfo lives in android.app.job.JobInfo (not android.app.JobInfo).
 */
public final class NetworkNotificationScheduler {
    private static final int JOB_ID = 9271;

    private NetworkNotificationScheduler() {
    }

    public static void schedule(Context context) {
        schedule(context, 0L);
    }

    public static void schedule(Context context, long delayMs) {
        if (context == null || android.os.Build.VERSION.SDK_INT < android.os.Build.VERSION_CODES.N) {
            return;
        }

        Context appContext = context.getApplicationContext();
        JobScheduler scheduler =
                (JobScheduler) appContext.getSystemService(Context.JOB_SCHEDULER_SERVICE);

        if (scheduler == null) {
            return;
        }

        long safeDelay = Math.max(0L, delayMs);

        // Deliberately do not use an override deadline here. The job must wait
        // for a real network connection instead of running while offline.
        // This is what makes missed updates arrive automatically after Wi-Fi
        // or mobile data becomes available, even when the app UI is closed.
        JobInfo job = new JobInfo.Builder(
                JOB_ID,
                new ComponentName(appContext, NetworkNotificationJobService.class))
                .setRequiredNetworkType(JobInfo.NETWORK_TYPE_ANY)
                .setPersisted(true)
                .setMinimumLatency(safeDelay)
                .setBackoffCriteria(
                        30L * 60L * 1000L,
                        JobInfo.BACKOFF_POLICY_EXPONENTIAL)
                .build();

        // schedule() replaces an existing job with the same ID.
        scheduler.schedule(job);
    }

    public static void cancel(Context context) {
        if (context == null || android.os.Build.VERSION.SDK_INT < android.os.Build.VERSION_CODES.N) {
            return;
        }

        JobScheduler scheduler =
                (JobScheduler) context.getApplicationContext()
                        .getSystemService(Context.JOB_SCHEDULER_SERVICE);

        if (scheduler != null) {
            scheduler.cancel(JOB_ID);
        }
    }
}
