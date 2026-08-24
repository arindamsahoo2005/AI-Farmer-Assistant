package com.arindam.aifarmerassistant.notifications;

import android.content.Context;
import android.content.SharedPreferences;
import org.json.JSONArray;
import org.json.JSONObject;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/** Small offline-first store for farmer reminders. */
public final class TaskReminderStore {
    private static final String PREFS = "farmer_task_reminders";
    private static final String KEY = "tasks";
    private TaskReminderStore() {}

    public static synchronized String add(Context c, String title, String crop, long when) {
        String id = UUID.randomUUID().toString();
        try {
            SharedPreferences p = c.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
            JSONArray a = new JSONArray(p.getString(KEY, "[]"));
            JSONObject o = new JSONObject();
            o.put("id", id); o.put("title", title); o.put("crop", crop); o.put("when", when);
            a.put(o);
            p.edit().putString(KEY, a.toString()).apply();
        } catch (Exception ignored) {}
        return id;
    }

    public static synchronized List<Task> all(Context c) {
        List<Task> out = new ArrayList<>();
        try {
            JSONArray a = new JSONArray(c.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getString(KEY, "[]"));
            for (int i=0;i<a.length();i++) {
                JSONObject o=a.getJSONObject(i);
                out.add(new Task(o.optString("id"), o.optString("title"), o.optString("crop"), o.optLong("when")));
            }
        } catch (Exception ignored) {}
        java.util.Collections.sort(out, (x,y)->Long.compare(x.when,y.when));
        return out;
    }

    public static synchronized Task find(Context c, String id) {
        for (Task t: all(c)) if (t.id.equals(id)) return t;
        return null;
    }

    public static synchronized void remove(Context c, String id) {
        try {
            SharedPreferences p=c.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
            JSONArray a=new JSONArray(p.getString(KEY,"[]"));
            JSONArray out=new JSONArray();
            for(int i=0;i<a.length();i++) if(!id.equals(a.getJSONObject(i).optString("id"))) out.put(a.getJSONObject(i));
            p.edit().putString(KEY,out.toString()).apply();
        } catch(Exception ignored) {}
    }

    public static final class Task {
        public final String id,title,crop; public final long when;
        public Task(String id,String title,String crop,long when){this.id=id;this.title=title;this.crop=crop;this.when=when;}
    }
}
