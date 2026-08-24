package com.arindam.aifarmerassistant.notifications;

import android.content.Context;
import android.content.SharedPreferences;

public final class NotificationPrefs {
    private static final String NAME = "notification_settings";
    private static final String WEATHER = "weather_enabled";
    private static final String RAIN = "rain_enabled";
    private static final String STORM = "storm_enabled";
    private static final String EXTREME = "extreme_enabled";
    private static final String IRRIGATION = "irrigation_enabled";
    private static final String FERTILIZER = "fertilizer_enabled";
    private static final String PEST = "pest_enabled";
    private static final String HARVEST = "harvest_enabled";
    private static final String GOV = "government_enabled";
    private static final String MANDI = "mandi_enabled";
    private static final String DISEASE = "disease_enabled";
    private static final String FARM = "farm_enabled";
    private static final String LAST_SCHEME = "last_scheme_index";
    private NotificationPrefs() {}
    private static SharedPreferences p(Context c) { return c.getSharedPreferences(NAME, Context.MODE_PRIVATE); }
    private static boolean get(Context c, String k) { return p(c).getBoolean(k, true); }
    private static void set(Context c, String k, boolean v) { p(c).edit().putBoolean(k, v).apply(); }
    public static boolean weatherEnabled(Context c) { return get(c, WEATHER); }
    public static void setWeatherEnabled(Context c, boolean v) { set(c, WEATHER, v); }
    public static boolean rainEnabled(Context c) { return get(c, RAIN); }
    public static void setRainEnabled(Context c, boolean v) { set(c, RAIN, v); }
    public static boolean stormEnabled(Context c) { return get(c, STORM); }
    public static void setStormEnabled(Context c, boolean v) { set(c, STORM, v); }
    public static boolean extremeEnabled(Context c) { return get(c, EXTREME); }
    public static void setExtremeEnabled(Context c, boolean v) { set(c, EXTREME, v); }
    public static boolean irrigationEnabled(Context c) { return get(c, IRRIGATION); }
    public static void setIrrigationEnabled(Context c, boolean v) { set(c, IRRIGATION, v); }
    public static boolean fertilizerEnabled(Context c) { return get(c, FERTILIZER); }
    public static void setFertilizerEnabled(Context c, boolean v) { set(c, FERTILIZER, v); }
    public static boolean pestEnabled(Context c) { return get(c, PEST); }
    public static void setPestEnabled(Context c, boolean v) { set(c, PEST, v); }
    public static boolean harvestEnabled(Context c) { return get(c, HARVEST); }
    public static void setHarvestEnabled(Context c, boolean v) { set(c, HARVEST, v); }
    public static boolean governmentEnabled(Context c) { return get(c, GOV); }
    public static void setGovernmentEnabled(Context c, boolean v) { set(c, GOV, v); }
    public static boolean mandiEnabled(Context c) { return get(c, MANDI); }
    public static void setMandiEnabled(Context c, boolean v) { set(c, MANDI, v); }
    public static boolean diseaseEnabled(Context c) { return get(c, DISEASE); }
    public static void setDiseaseEnabled(Context c, boolean v) { set(c, DISEASE, v); }
    public static boolean farmEnabled(Context c) { return get(c, FARM); }
    public static void setFarmEnabled(Context c, boolean v) { set(c, FARM, v); }
    public static int lastScheme(Context c) { return p(c).getInt(LAST_SCHEME, -1); }
    public static void setLastScheme(Context c, int v) { p(c).edit().putInt(LAST_SCHEME, v).apply(); }
}
