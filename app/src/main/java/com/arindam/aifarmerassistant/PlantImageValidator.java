package com.arindam.aifarmerassistant;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Second-stage visual gate used before the PlantVillage classifier.
 * It prevents the closed-set disease model from being forced to
 * classify people, furniture, containers, vehicles, etc. as diseases.
 */
public class PlantImageValidator {

    public interface CallbackResult {
        void onResult(boolean isPlant, String cropHint);
        void onError(String message);
    }

    private final Handler mainHandler = new Handler(Looper.getMainLooper());

    public void validate(Bitmap bitmap, CallbackResult callback) {
        if (bitmap == null) {
            callback.onError("No image selected.");
            return;
        }

        if (BuildConfig.GEMINI_API_KEY == null || BuildConfig.GEMINI_API_KEY.trim().isEmpty()) {
            callback.onError("Plant image validation is unavailable because the Gemini API key is missing.");
            return;
        }

        Bitmap safeBitmap = Bitmap.createScaledBitmap(bitmap, 768, 768, true);
        String base64;
        try {
            base64 = ImageUtils.bitmapToBase64(safeBitmap);
        } catch (Exception e) {
            callback.onError("Could not prepare the image for validation.");
            return;
        }

        List<VisionPart> parts = new ArrayList<>();
        parts.add(new VisionPart(validationPrompt()));
        parts.add(new VisionPart(new InlineData("image/jpeg", base64)));

        List<VisionContent> contents = new ArrayList<>();
        contents.add(new VisionContent(parts));
        VisionRequest request = new VisionRequest(contents);

        RetrofitGeminiClient.getClient()
                .generateVisionContent(BuildConfig.GEMINI_API_KEY, request)
                .enqueue(new Callback<GeminiResponse>() {
                    @Override
                    public void onResponse(Call<GeminiResponse> call, Response<GeminiResponse> response) {
                        if (!response.isSuccessful() || response.body() == null
                                || response.body().getCandidates() == null
                                || response.body().getCandidates().isEmpty()
                                || response.body().getCandidates().get(0).getContent() == null
                                || response.body().getCandidates().get(0).getContent().getParts() == null
                                || response.body().getCandidates().get(0).getContent().getParts().isEmpty()) {
                            callback.onError("Plant image validation failed.");
                            return;
                        }

                        String text = response.body().getCandidates().get(0)
                                .getContent().getParts().get(0).getText();
                        callback.onResult(parsePlant(text), parseCrop(text));
                    }

                    @Override
                    public void onFailure(Call<GeminiResponse> call, Throwable t) {
                        callback.onError("Plant image validation is temporarily unavailable.");
                    }
                });
    }

    private String validationPrompt() {
        return "You are a plant-image verification assistant. Inspect the uploaded image itself.\n"
                + "Return exactly two lines and nothing else:\n"
                + "PLANT: YES or NO\n"
                + "CROP: crop name or UNKNOWN\n\n"
                + "PLANT=YES when any real living crop/plant/leaf/stem/stalk is clearly visible and is a meaningful part of the image.\n"
                + "Do NOT require a perfect leaf-only close-up. A field crop, rice/wheat stalks, partially visible leaves, or a plant with some background objects is still PLANT: YES.\n"
                + "PLANT=NO only when there is no real plant: people only, animals only, furniture, rooms, buckets, bottles, tools, vehicles, buildings, food, landscapes, soil-only images, screenshots, drawings, or random objects.\n"
                + "Do not diagnose disease. If the plant is visible but the crop is unclear, use CROP: UNKNOWN. Never reject a clearly visible plant just because the photo is imperfect.";
    }

    private boolean parsePlant(String text) {
        if (text == null) return false;
        String normalized = text.replace("**", "").replace("__", "").replace("`", "").replace("#", "").toUpperCase(java.util.Locale.US);
        int start = normalized.indexOf("PLANT:");
        if (start < 0) return false;
        int end = normalized.indexOf('\n', start);
        String line = end >= 0 ? normalized.substring(start, end) : normalized.substring(start);
        return line.contains("YES");
    }

    private String parseCrop(String text) {
        if (text == null) return "UNKNOWN";
        String normalized = text.replace("**", "").replace("__", "").replace("`", "").replace("#", "");
        String upper = normalized.toUpperCase(java.util.Locale.US);
        int start = upper.indexOf("CROP:");
        if (start < 0) return "UNKNOWN";
        int end = upper.indexOf('\n', start);
        String crop = end >= 0 ? normalized.substring(start + 5, end) : normalized.substring(start + 5);
        crop = crop.trim();
        return crop.isEmpty() ? "UNKNOWN" : crop;
    }
}
