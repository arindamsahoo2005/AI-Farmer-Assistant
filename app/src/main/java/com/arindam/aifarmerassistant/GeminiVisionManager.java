package com.arindam.aifarmerassistant;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;

import androidx.annotation.NonNull;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.ThreadLocalRandom;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import com.arindam.aifarmerassistant.GeminiPart;
import com.arindam.aifarmerassistant.VisionPart;

public class GeminiVisionManager {

    public interface GeminiCallback {

        void onSuccess(String result);

        void onError(String error);
    }

    private final Context context;
    private final String apiKey;

    /*
     * Prevent multiple Gemini requests from running at the
     * same time for this manager.
     */
    private final AtomicBoolean requestRunning =
            new AtomicBoolean(false);

    /*
     * Maximum number of retries after the first request.
     *
     * Total attempts = 1 initial + 3 retries = 4 attempts.
     */
    private static final int MAX_RETRIES = 1;

    /* Retry delay for the single allowed retry. */
    private static final long INITIAL_RETRY_DELAY_MS = 500L;

    private final Handler mainHandler =
            new Handler(Looper.getMainLooper());

    public GeminiVisionManager(Context context) {

        this.context = context.getApplicationContext();

        this.apiKey = BuildConfig.GEMINI_API_KEY;
    }

    private VisionRequest createVisionRequest(Bitmap bitmap) {

        // Keep the network payload compact. A phone photo can be 3000-5000 px wide;
        // sending that full bitmap makes the vision request unnecessarily slow.
        Bitmap requestBitmap = resizeForVision(bitmap, 768);
        String base64 =
                ImageUtils.bitmapToBase64(requestBitmap);

        InlineData inlineData =
                new InlineData(
                        "image/jpeg",
                        base64
                );

        VisionPart promptPart =
                new VisionPart(
                        PromptManager.cropDiseasePrompt()
                );

        VisionPart imagePart =
                new VisionPart(
                        inlineData
                );

        List<VisionPart> parts =
                new ArrayList<>();

        parts.add(promptPart);
        parts.add(imagePart);

        VisionContent content =
                new VisionContent(parts);

        List<VisionContent> contents =
                new ArrayList<>();

        contents.add(content);

        VisionRequest request = new VisionRequest(contents);
        request.setGenerationConfig(new VisionRequest.GenerationConfig(320, "low"));
        return request;
    }

    private Bitmap resizeForVision(Bitmap source, int maxSide) {
        if (source == null) return null;
        int width = source.getWidth();
        int height = source.getHeight();
        int largest = Math.max(width, height);
        if (largest <= maxSide) return source;

        float scale = (float) maxSide / (float) largest;
        int newWidth = Math.max(1, Math.round(width * scale));
        int newHeight = Math.max(1, Math.round(height * scale));
        return Bitmap.createScaledBitmap(source, newWidth, newHeight, true);
    }

    public void detectCropDisease(
            Bitmap bitmap,
            GeminiCallback callback
    ) {

        if (callback == null) {
            return;
        }

        if (bitmap == null) {

            callback.onError(
                    "Please select an image."
            );

            return;
        }

        /*
         * Prevent accidental double taps or multiple
         * simultaneous Gemini requests.
         */
        if (!requestRunning.compareAndSet(false, true)) {

            callback.onError(
                    "Analysis is already running. Please wait."
            );

            return;
        }

        VisionRequest request;

        try {

            request =
                    createVisionRequest(bitmap);

        } catch (Exception e) {

            requestRunning.set(false);

            callback.onError(
                    "Could not prepare the image: "
                            + safeMessage(e)
            );

            return;
        }

        sendRequest(
                request,
                callback,
                0
        );
    }

    private void sendRequest(
            VisionRequest request,
            GeminiCallback callback,
            int retryCount
    ) {

        Call<GeminiResponse> call;

        try {

            call =
                    RetrofitGeminiClient
                            .getClient()
                            .generateVisionContent(
                                    apiKey,
                                    request
                            );

        } catch (Exception e) {

            requestRunning.set(false);

            callback.onError(
                    "Could not connect to Gemini: "
                            + safeMessage(e)
            );

            return;
        }

        call.enqueue(new Callback<GeminiResponse>() {

            @Override
            public void onResponse(
                    @NonNull Call<GeminiResponse> call,
                    @NonNull Response<GeminiResponse> response
            ) {

                int code = response.code();

                /*
                 * ================================
                 * SUCCESS
                 * ================================
                 */

                if (response.isSuccessful()) {

                    GeminiResponse body =
                            response.body();

                    if (body == null) {

                        finishWithError(
                                callback,
                                "Empty response from Gemini."
                        );

                        return;
                    }

                    if (body.getCandidates() == null
                            || body.getCandidates().isEmpty()) {

                        finishWithError(
                                callback,
                                "No AI response received from Gemini."
                        );

                        return;
                    }

                    GeminiCandidate candidate =
                            body.getCandidates().get(0);

                    if (candidate == null
                            || candidate.getContent() == null) {

                        finishWithError(
                                callback,
                                "Invalid AI response from Gemini."
                        );

                        return;
                    }

                    parseGeminiResponse(
                            candidate,
                            callback
                    );

                    return;
                }

                /*
                 * ================================
                 * HTTP 429
                 * ================================
                 *
                 * Too many requests / quota.
                 */

                if (code == 429) {

                    if (retryCount < MAX_RETRIES) {

                        scheduleRetry(
                                request,
                                callback,
                                retryCount,
                                "Gemini rate limit reached."
                        );

                    } else {

                        finishWithError(
                                callback,
                                "Gemini quota/rate limit reached (429).\n\n"
                                        + "Please wait and try again later. "
                                        + "If this continues, check your Gemini "
                                        + "API quota in Google AI Studio."
                        );
                    }

                    return;
                }

                /*
                 * ================================
                 * HTTP 503
                 * ================================
                 *
                 * Gemini temporarily unavailable.
                 */

                if (code == 503) {

                    if (retryCount < MAX_RETRIES) {

                        scheduleRetry(
                                request,
                                callback,
                                retryCount,
                                "Gemini is temporarily unavailable."
                        );

                    } else {

                        finishWithError(
                                callback,
                                "Gemini is temporarily unavailable (503).\n\n"
                                        + "Please try again in a moment."
                        );
                    }

                    return;
                }

                /*
                 * ================================
                 * HTTP 500
                 * ================================
                 */

                if (code == 500) {

                    if (retryCount < MAX_RETRIES) {

                        scheduleRetry(
                                request,
                                callback,
                                retryCount,
                                "Gemini server error."
                        );

                    } else {

                        finishWithError(
                                callback,
                                "Gemini server error (500).\n\n"
                                        + "Please try again later."
                        );
                    }

                    return;
                }

                /*
                 * ================================
                 * HTTP 400
                 * ================================
                 */

                if (code == 400) {

                    finishWithError(
                            callback,
                            "Invalid Gemini request (400).\n\n"
                                    + "The image or request sent to Gemini "
                                    + "was not accepted."
                    );

                    return;
                }

                /*
                 * ================================
                 * HTTP 401 / 403
                 * ================================
                 */

                if (code == 401 || code == 403) {

                    finishWithError(
                            callback,
                            "Gemini API authentication error ("
                                    + code
                                    + ").\n\n"
                                    + "Check your GEMINI_API_KEY and "
                                    + "API access."
                    );

                    return;
                }

                /*
                 * ================================
                 * HTTP 404
                 * ================================
                 */

                if (code == 404) {

                    finishWithError(
                            callback,
                            "Gemini model or API endpoint not found (404).\n\n"
                                    + "Check the Gemini model configured "
                                    + "in GeminiService.java."
                    );

                    return;
                }

                /*
                 * ================================
                 * OTHER HTTP ERROR
                 * ================================
                 */

                String errorBody = "";

                try {

                    if (response.errorBody() != null) {

                        errorBody =
                                response.errorBody()
                                        .string();

                    }

                } catch (Exception ignored) {
                }

                if (errorBody.length() > 500) {

                    errorBody =
                            errorBody.substring(0, 500);
                }

                String message =
                        "Gemini HTTP Error: "
                                + code;

                if (!errorBody.trim().isEmpty()) {

                    message +=
                            "\n\n"
                                    + errorBody;
                }

                finishWithError(
                        callback,
                        message
                );
            }

            @Override
            public void onFailure(
                    @NonNull Call<GeminiResponse> call,
                    @NonNull Throwable t
            ) {

                /*
                 * Don't retry if the request was cancelled.
                 */
                if (call.isCanceled()) {

                    finishWithError(
                            callback,
                            "Gemini request was cancelled."
                    );

                    return;
                }

                /*
                 * Network errors can be temporary, so retry them.
                 */
                if (retryCount < MAX_RETRIES) {

                    scheduleRetry(
                            request,
                            callback,
                            retryCount,
                            "Network connection problem."
                    );

                } else {

                    finishWithError(
                            callback,
                            "Unable to connect to Gemini.\n\n"
                                    + "Check your internet connection "
                                    + "and try again.\n\n"
                                    + safeMessage(t)
                    );
                }
            }
        });
    }

    private void scheduleRetry(
            VisionRequest request,
            GeminiCallback callback,
            int retryCount,
            String reason
    ) {

        /* Short exponential backoff for the single allowed retry. */

        long exponentialDelay =
                INITIAL_RETRY_DELAY_MS
                        * (1L << retryCount);

        /*
         * Add small random jitter so repeated requests
         * don't all retry at exactly the same time.
         */
        long jitter = 0;

        try {

            jitter =
                    ThreadLocalRandom.current()
                            .nextLong(0, 1000);

        } catch (Exception ignored) {
        }

        long delay =
                exponentialDelay + jitter;

        int nextRetry =
                retryCount + 1;

        mainHandler.postDelayed(
                () -> sendRequest(
                        request,
                        callback,
                        nextRetry
                ),
                delay
        );
    }

    private void parseGeminiResponse(
            GeminiCandidate candidate,
            GeminiCallback callback
    ) {

        if (candidate == null
                || candidate.getContent() == null) {

            finishWithError(
                    callback,
                    "Empty AI response."
            );

            return;
        }

        if (candidate.getContent().getParts() == null
                || candidate.getContent()
                .getParts()
                .isEmpty()) {

            finishWithError(
                    callback,
                    "No response parts found."
            );

            return;
        }

        StringBuilder builder =
                new StringBuilder();


        for (GeminiPart part :
                candidate.getContent().getParts()) {

            if (part == null) {
                continue;
            }

            if (part.getText() != null) {

                builder.append(
                        part.getText()
                );

                builder.append("\n");
            }
        }

        String result =
                builder.toString().trim();

        if (result.isEmpty()) {

            finishWithError(
                    callback,
                    "Gemini returned an empty answer."
            );

            return;
        }

        requestRunning.set(false);

        mainHandler.post(
                () -> callback.onSuccess(result)
        );
    }

    private void finishWithError(
            GeminiCallback callback,
            String error
    ) {

        requestRunning.set(false);

        mainHandler.post(
                () -> callback.onError(
                        error == null
                                || error.trim().isEmpty()
                                ? "Unknown Gemini error."
                                : error
                )
        );
    }

    private String safeMessage(
            Throwable throwable
    ) {

        if (throwable == null) {

            return "Unknown error.";
        }

        String message =
                throwable.getMessage();

        if (message == null
                || message.trim().isEmpty()) {

            return throwable
                    .getClass()
                    .getSimpleName();
        }

        return message;
    }
}