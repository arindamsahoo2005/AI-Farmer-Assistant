package com.arindam.aifarmerassistant;

import androidx.annotation.NonNull;
import com.arindam.aifarmerassistant.weather.WeatherResponse;
import java.util.Collections;


import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class WeatherAiManager {

    public interface WeatherAdviceCallback {
        void onSuccess(String advice);
        void onError(String error);
    }

    public void generateAdvice(
            WeatherResponse weather,
            WeatherAdviceCallback callback
    ) {

        String prompt =
                "You are an agricultural expert.\n\n" +
                        "Current Weather:\n" +
                        "Temperature: " + weather.getTemperature() + "°C\n" +
                        "Humidity: " + weather.getHumidity() + "%\n" +
                        "Wind Speed: " + weather.getWindSpeed() + " km/h\n" +
                        "Condition: " + weather.getCondition() + "\n\n" +

                        "Reply in this exact format:\n\n" +

                        "🌾 Farming Advice\n" +
                        "• Short summary\n\n" +

                        "💧 Irrigation\n" +
                        "• Recommendation\n\n" +

                        "🌱 Crop Care\n" +
                        "• Recommendation\n\n" +

                        "⚠ Precautions\n" +
                        "• Recommendation\n\n" +

                        "Keep the answer under 120 words and use simple English.";

        GeminiPart part = new GeminiPart(prompt);

        GeminiContent content =
                new GeminiContent(Collections.singletonList(part));

        GeminiRequest request =
                new GeminiRequest(Collections.singletonList(content));

        GeminiService service =
                RetrofitGeminiClient.getClient();

        service.generateContent(GeminiApi.API_KEY, request)
                .enqueue(new Callback<GeminiResponse>() {

                    @Override
                    public void onResponse(
                            @NonNull Call<GeminiResponse> call,
                            @NonNull Response<GeminiResponse> response) {

                        if (response.isSuccessful()
                                && response.body() != null
                                && response.body().getCandidates() != null
                                && !response.body().getCandidates().isEmpty()) {

                            String advice =
                                    response.body()
                                            .getCandidates()
                                            .get(0)
                                            .getContent()
                                            .getParts()
                                            .get(0)
                                            .getText();

                            callback.onSuccess(advice);

                        } else {

                            if (response.code() == 503) {
                                callback.onError("SERVICE_UNAVAILABLE");
                            } else if (response.code() == 429) {
                                callback.onError("RATE_LIMIT");
                            } else {
                                callback.onError("UNKNOWN");
                            }
                        }
                    }

                    @Override
                    public void onFailure(
                            @NonNull Call<GeminiResponse> call,
                            @NonNull Throwable t) {

                        callback.onError("Network Error: " + t.getMessage());
                    }
                });
    }
}