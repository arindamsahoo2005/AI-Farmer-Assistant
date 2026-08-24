package com.arindam.aifarmerassistant.utils;

import com.cloudinary.android.MediaManager;

import java.util.HashMap;
import java.util.Map;

public class CloudinaryManager {

    private static boolean initialized = false;

    public static void init() {

        if (initialized) return;

        Map<String, String> config = new HashMap<>();

        config.put("cloud_name", "YOUR_CLOUD_NAME");

        MediaManager.init(
                com.arindam.aifarmerassistant.MyApplication.getAppContext(),
                config
        );

        initialized = true;
    }
}