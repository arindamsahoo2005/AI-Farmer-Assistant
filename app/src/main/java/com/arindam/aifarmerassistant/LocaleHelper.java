package com.arindam.aifarmerassistant;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;

import java.util.Locale;

public class LocaleHelper {

    private static final String PREF_NAME = "settings";
    private static final String KEY_LANGUAGE = "language";

    public static void saveLanguage(Context context, String language) {
        SharedPreferences preferences =
                context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);

        preferences.edit().putString(KEY_LANGUAGE, language).apply();
    }

    public static String getLanguage(Context context) {
        SharedPreferences preferences =
                context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);

        return preferences.getString(KEY_LANGUAGE, "en");
    }

    public static Context applyLanguage(Context context) {

        String language = getLanguage(context);

        Locale locale = new Locale(language);
        Locale.setDefault(locale);

        Configuration configuration =
                new Configuration(context.getResources().getConfiguration());

        configuration.setLocale(locale);

        return context.createConfigurationContext(configuration);
    }
}