package com.arindam.aifarmerassistant;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Switch;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.arindam.aifarmerassistant.notifications.NotificationPrefs;
import com.arindam.aifarmerassistant.notifications.NotificationScheduler;

public class SettingsActivity extends BaseActivity {
    private Spinner spinnerLanguage; private Button btnSaveLanguage; private Switch switchDark;
    @Override protected void onCreate(Bundle savedInstanceState){super.onCreate(savedInstanceState);setContentView(R.layout.activity_settings);
        spinnerLanguage=findViewById(R.id.spinnerLanguage); btnSaveLanguage=findViewById(R.id.btnSaveLanguage); switchDark=findViewById(R.id.switchDarkMode);
        String[] languages={"English","Hindi","Bengali","Odia","Assamese","Marathi","Tamil","Telugu","Kannada","Gujarati"}; ArrayAdapter<String> adapter=new ArrayAdapter<>(this,android.R.layout.simple_spinner_item,languages);adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);spinnerLanguage.setAdapter(adapter);
        String saved=LocaleHelper.getLanguage(this);spinnerLanguage.setSelection(languageIndex(saved));
        bind(R.id.switchWeatherNotifications,NotificationPrefs.weatherEnabled(this),(v)->{NotificationPrefs.setWeatherEnabled(this,v);});
        bind(R.id.switchRainAlerts,NotificationPrefs.rainEnabled(this),(v)->NotificationPrefs.setRainEnabled(this,v));
        bind(R.id.switchStormAlerts,NotificationPrefs.stormEnabled(this),(v)->NotificationPrefs.setStormEnabled(this,v));
        bind(R.id.switchExtremeAlerts,NotificationPrefs.extremeEnabled(this),(v)->NotificationPrefs.setExtremeEnabled(this,v));
        bind(R.id.switchIrrigationAlerts,NotificationPrefs.irrigationEnabled(this),(v)->NotificationPrefs.setIrrigationEnabled(this,v));
        bind(R.id.switchFertilizerAlerts,NotificationPrefs.fertilizerEnabled(this),(v)->NotificationPrefs.setFertilizerEnabled(this,v));
        bind(R.id.switchPestAlerts,NotificationPrefs.pestEnabled(this),(v)->NotificationPrefs.setPestEnabled(this,v));
        bind(R.id.switchHarvestAlerts,NotificationPrefs.harvestEnabled(this),(v)->NotificationPrefs.setHarvestEnabled(this,v));
        bind(R.id.switchGovernmentNotifications,NotificationPrefs.governmentEnabled(this),(v)->NotificationPrefs.setGovernmentEnabled(this,v));
        bind(R.id.switchMandiAlerts,NotificationPrefs.mandiEnabled(this),(v)->NotificationPrefs.setMandiEnabled(this,v));
        bind(R.id.switchDiseaseAlerts,NotificationPrefs.diseaseEnabled(this),(v)->NotificationPrefs.setDiseaseEnabled(this,v));
        bind(R.id.switchFarmAlerts,NotificationPrefs.farmEnabled(this),(v)->NotificationPrefs.setFarmEnabled(this,v));
        String theme=getSharedPreferences("settings",MODE_PRIVATE).getString("theme_mode","system");switchDark.setChecked("dark".equals(theme));
        switchDark.setOnCheckedChangeListener((b,checked)->{getSharedPreferences("settings",MODE_PRIVATE).edit().putString("theme_mode",checked?"dark":"light").apply();AppCompatDelegate.setDefaultNightMode(checked?AppCompatDelegate.MODE_NIGHT_YES:AppCompatDelegate.MODE_NIGHT_NO);recreate();});
        btnSaveLanguage.setOnClickListener(v->{String selected=spinnerLanguage.getSelectedItem().toString();String code=languageCode(selected);LocaleHelper.saveLanguage(this,code);LocaleHelper.applyLanguage(this);Intent i=new Intent(this,MainActivity.class);i.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK|Intent.FLAG_ACTIVITY_CLEAR_TASK);startActivity(i);finish();});
        requestNotificationPermissionIfNeeded(); NotificationScheduler.schedule(this);
    }
    private void bind(int id,boolean checked,final ToggleAction action){Switch s=findViewById(id);s.setChecked(checked);s.setOnCheckedChangeListener((b,v)->{action.run(v);requestNotificationPermissionIfNeeded();NotificationScheduler.schedule(this);});}
    private interface ToggleAction{void run(boolean v);}
    private void requestNotificationPermissionIfNeeded(){if(Build.VERSION.SDK_INT>=33&&ContextCompat.checkSelfPermission(this,Manifest.permission.POST_NOTIFICATIONS)!=PackageManager.PERMISSION_GRANTED)ActivityCompat.requestPermissions(this,new String[]{Manifest.permission.POST_NOTIFICATIONS},9001);}
    private int languageIndex(String code) {
        String[] codes={"en","hi","bn","or","as","mr","ta","te","kn","gu"};
        for (int i=0;i<codes.length;i++) if (codes[i].equals(code)) return i;
        return 0;
    }

    private String languageCode(String name) {
        if ("Hindi".equals(name)) return "hi";
        if ("Bengali".equals(name)) return "bn";
        if ("Odia".equals(name)) return "or";
        if ("Assamese".equals(name)) return "as";
        if ("Marathi".equals(name)) return "mr";
        if ("Tamil".equals(name)) return "ta";
        if ("Telugu".equals(name)) return "te";
        if ("Kannada".equals(name)) return "kn";
        if ("Gujarati".equals(name)) return "gu";
        return "en";
    }

}
