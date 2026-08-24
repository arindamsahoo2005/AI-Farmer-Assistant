package com.arindam.aifarmerassistant.notifications;

import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;

import java.util.Map;

public class FarmerMessagingService extends FirebaseMessagingService {

    @Override
    public void onMessageReceived(RemoteMessage message) {
        Map<String, String> data = message.getData();

        String title = data.get("title");
        String body = data.get("body");

        if (message.getNotification() != null) {
            if (message.getNotification().getTitle() != null) {
                title = message.getNotification().getTitle();
            }
            if (message.getNotification().getBody() != null) {
                body = message.getNotification().getBody();
            }
        }

        if (title == null || title.trim().isEmpty()) {
            title = "AI Farmer Assistant";
        }

        if (body == null || body.trim().isEmpty()) {
            body = "New agriculture information is available.";
        }

        String type = data.get("type");
        boolean weather = "weather".equalsIgnoreCase(type);

        String target = weather ? "weather" : "government";
        String channel = weather
                ? NotificationManagerHelper.CHANNEL_WEATHER
                : NotificationManagerHelper.CHANNEL_GOVERNMENT;

        NotificationManagerHelper.show(
                this,
                (int) (System.currentTimeMillis() & 0x7fffffff),
                channel,
                title,
                body,
                target
        );
    }

    @Override
    public void onNewToken(String token) {
        subscribeToTopics();
    }

    public static void subscribeToTopics() {
        com.google.firebase.messaging.FirebaseMessaging.getInstance()
                .subscribeToTopic("government_agriculture");

        com.google.firebase.messaging.FirebaseMessaging.getInstance()
                .subscribeToTopic("weather_forecast");
    }
}
