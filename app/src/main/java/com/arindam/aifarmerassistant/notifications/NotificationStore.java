package com.arindam.aifarmerassistant.notifications;

import android.content.Context;
import android.content.SharedPreferences;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public final class NotificationStore {
    private static final String PREFS = "notification_history";
    private static final String KEY = "items";
    private static final String SCHEMA = "schema";
    private static final int SCHEMA_VERSION = 4;
    private static final int MAX = 50;
    private NotificationStore() {}

    private static void ensureSchema(Context context) {
        SharedPreferences p = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        if (p.getInt(SCHEMA, 0) < SCHEMA_VERSION) {
            // Clear test/stale notifications from older project builds.
            // New real weather, scheme and reminder notifications are stored
            // normally after this migration.
            p.edit().remove(KEY).putInt(SCHEMA, SCHEMA_VERSION).apply();
        }
    }

    public static synchronized void add(Context context, String title, String message, String type) {
        try {
            ensureSchema(context);
            SharedPreferences p = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
            JSONArray old = new JSONArray(p.getString(KEY, "[]"));
            JSONArray out = new JSONArray();
            JSONObject item = new JSONObject();
            item.put("title", title);
            item.put("message", message);
            item.put("type", type);
            item.put("time", System.currentTimeMillis());
            item.put("read", false);
            out.put(item);
            for (int i = 0; i < old.length() && i < MAX - 1; i++) out.put(old.getJSONObject(i));
            p.edit().putString(KEY, out.toString()).apply();
        } catch (Exception ignored) {}
    }

    public static synchronized List<Item> getAll(Context context) {
        ensureSchema(context);
        List<Item> result = new ArrayList<>();
        try {
            JSONArray a = new JSONArray(context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getString(KEY, "[]"));
            for (int i = 0; i < a.length(); i++) {
                JSONObject o = a.getJSONObject(i);
                result.add(new Item(o.optString("title"), o.optString("message"), o.optString("type"), o.optLong("time"), o.optBoolean("read", false)));
            }
        } catch (Exception ignored) {}
        return result;
    }

    public static void markAllRead(Context context) {
        ensureSchema(context);
        try {
            JSONArray a = new JSONArray(context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getString(KEY, "[]"));
            for (int i = 0; i < a.length(); i++) a.getJSONObject(i).put("read", true);
            context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit().putString(KEY, a.toString()).apply();
        } catch (Exception ignored) {}
    }

    public static int unreadCount(Context context) {
        int count = 0;
        for (Item i : getAll(context)) if (!i.read) count++;
        return count;
    }

    public static final class Item {
        public final String title, message, type;
        public final long time;
        public final boolean read;
        public Item(String title, String message, String type, long time, boolean read) {
            this.title = title; this.message = message; this.type = type; this.time = time; this.read = read;
        }
    }
}
