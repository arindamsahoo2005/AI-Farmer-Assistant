package com.arindam.aifarmerassistant.notifications;

import android.Manifest;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import com.arindam.aifarmerassistant.NotificationCenterActivity;
import com.arindam.aifarmerassistant.R;

public class ReminderReceiver extends BroadcastReceiver {
    @Override public void onReceive(Context c, Intent intent) {
        if (Intent.ACTION_BOOT_COMPLETED.equals(intent.getAction())
                || Intent.ACTION_TIME_CHANGED.equals(intent.getAction())
                || Intent.ACTION_TIMEZONE_CHANGED.equals(intent.getAction())
                || Intent.ACTION_MY_PACKAGE_REPLACED.equals(intent.getAction())) {
            for (TaskReminderStore.Task t : TaskReminderStore.all(c)) {
                if (t.when > System.currentTimeMillis()) ReminderScheduler.schedule(c, t.id, t.when);
            }
            return;
        }
        String id=intent.getStringExtra("task_id");
        if(id==null) return;
        TaskReminderStore.Task t=TaskReminderStore.find(c,id);
        if(t==null) return;
        // Always record the reminder in the app notification center, even if
        // Android notification permission is currently denied. This prevents
        // a reminder from silently disappearing.
        String text=(t.crop==null||t.crop.trim().isEmpty()) ? "Your farm task is due now." : "Crop: "+t.crop+" • Your farm task is due now.";
        NotificationStore.add(c,"🌾 Farm reminder: "+t.title,text,"reminder");

        NotificationManagerHelper.createChannels(c);
        if(android.os.Build.VERSION.SDK_INT>=33 && c.checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS)!=PackageManager.PERMISSION_GRANTED) {
            // Do not delete the reminder when notification permission is denied.
            // Keeping it allows the app to reschedule it after the user enables
            // notifications instead of silently losing the task.
            return;
        }
        Intent open=new Intent(c, NotificationCenterActivity.class).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK|Intent.FLAG_ACTIVITY_CLEAR_TOP);
        PendingIntent pi=PendingIntent.getActivity(c, Math.abs(id.hashCode()), open, PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);
        NotificationCompat.Builder b=new NotificationCompat.Builder(c, NotificationManagerHelper.CHANNEL_REMINDERS)
                .setSmallIcon(R.drawable.ic_notification).setContentTitle("🌾 Farm reminder: "+t.title)
                .setContentText(text).setStyle(new NotificationCompat.BigTextStyle().bigText(text))
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setVisibility(NotificationCompat.VISIBILITY_PUBLIC)
                .setDefaults(NotificationCompat.DEFAULT_ALL)
                .setAutoCancel(true).setContentIntent(pi);
        NotificationManagerCompat.from(c).notify(Math.abs(id.hashCode()),b.build());
        TaskReminderStore.remove(c,id);
    }
}
