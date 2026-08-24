package com.arindam.aifarmerassistant.network;

import com.arindam.aifarmerassistant.BuildConfig;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface MandiApiService {

    @GET("resource/9ef84268-d588-465a-a308-a864a43d0070")
    Call<ApiResponse> getMandiPrices(

            @Query("api-key")
            String apiKey,

            @Query("format")
            String format,

            @Query("limit")
            int limit,

            @Query("filters[commodity]")
            String commodity

    );

}