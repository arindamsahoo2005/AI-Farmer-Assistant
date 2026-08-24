package com.arindam.aifarmerassistant.notifications;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;

public final class ReminderScheduler {
    private ReminderScheduler() {}
    public static void schedule(Context c, String id, long when) {
        AlarmManager am=(AlarmManager)c.getSystemService(Context.ALARM_SERVICE);
        if(am==null || when<=System.currentTimeMillis()) return;
        Intent i=new Intent(c, ReminderReceiver.class).putExtra("task_id",id);
        PendingIntent pi=PendingIntent.getBroadcast(c, id.hashCode(), i, PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            // Exact alarms are used whenever Android has granted the special
            // alarm access. This is what makes a farmer reminder fire at the
            // selected minute even while the phone is locked/dozing.
            if (am.canScheduleExactAlarms()) {
                am.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, when, pi);
                return;
            }

            // If exact-alarm access is not granted, still schedule an
            // idle-safe alarm. Android may deliver it a little later, but it
            // will not be silently lost.
            am.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, when, pi);
            return;
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            am.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, when, pi);
        } else {
            am.set(AlarmManager.RTC_WAKEUP, when, pi);
        }
    }
    public static void cancel(Context c,String id){
        AlarmManager am=(AlarmManager)c.getSystemService(Context.ALARM_SERVICE); if(am==null)return;
        Intent i=new Intent(c,ReminderReceiver.class).putExtra("task_id",id);
        PendingIntent pi=PendingIntent.getBroadcast(c,id.hashCode(),i,PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);
        am.cancel(pi);
    }
}
