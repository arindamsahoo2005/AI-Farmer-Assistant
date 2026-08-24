package com.arindam.aifarmerassistant;

import android.content.Intent;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.core.content.ContextCompat;

import com.arindam.aifarmerassistant.notifications.NotificationStore;
import com.arindam.aifarmerassistant.schemes.GovernmentSchemesActivity;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class NotificationCenterActivity extends BaseActivity {
    private LinearLayout list;

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notification_center);
        list = findViewById(R.id.notificationList);
        findViewById(R.id.btnMarkAllRead).setOnClickListener(v -> {
            NotificationStore.markAllRead(this);
            render();
        });
        render();
    }

    @Override
    protected void onResume() {
        super.onResume();
        render();
    }

    private void render() {
        list.removeAllViews();
        List<NotificationStore.Item> items = NotificationStore.getAll(this);
        if (items.isEmpty()) {
            TextView empty = new TextView(this);
            empty.setText("No notifications yet");
            empty.setTextSize(17);
            empty.setGravity(Gravity.CENTER);
            empty.setPadding(24, 80, 24, 80);
            list.addView(empty);
            return;
        }
        SimpleDateFormat fmt = new SimpleDateFormat("dd MMM, hh:mm a", Locale.getDefault());
        for (NotificationStore.Item item : items) {
            View card = getLayoutInflater().inflate(R.layout.item_notification, list, false);
            TextView title = card.findViewById(R.id.notificationTitle);
            TextView message = card.findViewById(R.id.notificationMessage);
            TextView time = card.findViewById(R.id.notificationTime);
            title.setText(item.title);
            message.setText(item.message);
            time.setText(fmt.format(new Date(item.time)));
            if (!item.read) card.setAlpha(1f); else card.setAlpha(.72f);
            card.setOnClickListener(v -> {
                if ("weather".equals(item.type)) {
                    startActivity(new Intent(this, WeatherActivity.class));
                } else if ("government".equals(item.type)) {
                    startActivity(new Intent(this, GovernmentSchemesActivity.class));
                } else if ("farm".equals(item.type) || "reminder".equals(item.type)) {
                    startActivity(new Intent(this, TaskReminderActivity.class));
                } else if ("mandi".equals(item.type)) {
                    startActivity(new Intent(this, MandiActivity.class));
                } else if ("disease".equals(item.type)) {
                    startActivity(new Intent(this, DiseaseActivity.class));
                }
            });
            list.addView(card);
        }
    }
}
