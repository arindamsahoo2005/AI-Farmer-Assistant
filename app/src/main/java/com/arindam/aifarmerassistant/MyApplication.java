package com.arindam.aifarmerassistant;

import android.app.Application;
import android.content.Context;

import com.cloudinary.android.MediaManager;

import java.util.HashMap;
import java.util.Map;

public class MyApplication extends Application {

    private static Context context;

    @Override
    public void onCreate() {
        super.onCreate();

        context = getApplicationContext();

        Map<String, String> config = new HashMap<>();

        config.put("cloud_name", "m3pqc4om");

        MediaManager.init(this, config);
    }

    public static Context getAppContext() {
        return context;
    }
}