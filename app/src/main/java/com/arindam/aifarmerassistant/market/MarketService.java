package com.arindam.aifarmerassistant.market;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface MarketService {

    @GET("resource/9ef84268-d588-465a-a308-a864a43d0070")
    Call<MarketResponse> getMarketPrices(
            @Query("api-key") String apiKey,
            @Query("format") String format,
            @Query("limit") int limit,
            @Query("offset") int offset,
            @Query("filters[commodity]") String commodity
    );
}
