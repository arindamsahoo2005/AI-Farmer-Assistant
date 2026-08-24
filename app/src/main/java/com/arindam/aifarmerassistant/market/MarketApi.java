package com.arindam.aifarmerassistant.market;

import com.arindam.aifarmerassistant.BuildConfig;

/** Configuration for the Government of India OGD mandi-price API.
 * The API key is read at build time from local.properties and exposed through BuildConfig.
 */
public final class MarketApi {

    private MarketApi() { }

    public static final String BASE_URL = "https://api.data.gov.in/";
    public static final String RESOURCE_ID = "9ef84268-d588-465a-a308-a864a43d0070";
    public static final String API_KEY = BuildConfig.DATA_GOV_API_KEY;

    public static boolean isConfigured() {
        return API_KEY != null && !API_KEY.trim().isEmpty();
    }
}
