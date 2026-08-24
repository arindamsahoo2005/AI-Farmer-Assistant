package com.arindam.aifarmerassistant;

import android.app.Application;
import androidx.appcompat.app.AppCompatDelegate;
import com.arindam.aifarmerassistant.notifications.NotificationManagerHelper;
import com.arindam.aifarmerassistant.notifications.NotificationScheduler;

import com.google.firebase.FirebaseApp;
import com.google.firebase.appcheck.FirebaseAppCheck;
import com.google.firebase.appcheck.playintegrity.PlayIntegrityAppCheckProviderFactory;

public class AiFarmerApplication extends Application {

    @Override
    public void onCreate() {
        super.onCreate();

        LocaleHelper.applyLanguage(this);
        String mode = getSharedPreferences("settings", MODE_PRIVATE).getString("theme_mode", "system");
        if ("dark".equals(mode)) AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
        else if ("light".equals(mode)) AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        else AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM);

        registerActivityLifecycleCallbacks(new ActivityLifecycleCallbacks() {
            @Override public void onActivityResumed(android.app.Activity activity) {
                TranslationManager.apply(activity);
            }
            @Override public void onActivityCreated(android.app.Activity a, android.os.Bundle b) {}
            @Override public void onActivityStarted(android.app.Activity a) {}
            @Override public void onActivityPaused(android.app.Activity a) {}
            @Override public void onActivityStopped(android.app.Activity a) {}
            @Override public void onActivitySaveInstanceState(android.app.Activity a, android.os.Bundle b) {}
            @Override public void onActivityDestroyed(android.app.Activity a) {}
        });

        FirebaseApp.initializeApp(this);
        NotificationManagerHelper.createChannels(this);
        NotificationScheduler.schedule(this);
        com.arindam.aifarmerassistant.notifications.NetworkNotificationScheduler.schedule(this);
        if (com.arindam.aifarmerassistant.notifications.NotificationPrefs.weatherEnabled(this)) com.google.firebase.messaging.FirebaseMessaging.getInstance().subscribeToTopic("weather_forecast");
        else com.google.firebase.messaging.FirebaseMessaging.getInstance().unsubscribeFromTopic("weather_forecast");
        if (com.arindam.aifarmerassistant.notifications.NotificationPrefs.governmentEnabled(this)) com.google.firebase.messaging.FirebaseMessaging.getInstance().subscribeToTopic("government_agriculture");
        else com.google.firebase.messaging.FirebaseMessaging.getInstance().unsubscribeFromTopic("government_agriculture");

        FirebaseAppCheck firebaseAppCheck =
                FirebaseAppCheck.getInstance();

        firebaseAppCheck.installAppCheckProviderFactory(
                PlayIntegrityAppCheckProviderFactory.getInstance()
        );
    }
}