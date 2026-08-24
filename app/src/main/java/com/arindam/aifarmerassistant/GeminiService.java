package com.arindam.aifarmerassistant;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface GeminiService {

    @Headers("Content-Type: application/json")
    @POST("v1beta/models/gemini-3.7-flash:generateContent")
    Call<GeminiResponse> generateContent(
            @Query("key") String apiKey,
            @Body GeminiRequest request
    );
    @POST("v1beta/models/gemini-3.7-flash:generateContent")
    Call<GeminiResponse> generateVisionContent(
            @Query("key") String apiKey,
            @Body VisionRequest request
    );
}