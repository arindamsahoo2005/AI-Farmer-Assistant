package com.arindam.aifarmerassistant.repository;

import android.util.Log;

import com.arindam.aifarmerassistant.BuildConfig;
import com.arindam.aifarmerassistant.Mandi;
import com.arindam.aifarmerassistant.network.ApiResponse;
import com.arindam.aifarmerassistant.network.MandiApiService;
import com.arindam.aifarmerassistant.network.MandiResponse;
import com.arindam.aifarmerassistant.network.RetrofitClient;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MandiRepository {

    public interface RepositoryCallback {
        void onSuccess(List<Mandi> mandiList);
        void onFailure(String message);
    }

    private final MandiApiService apiService;

    public MandiRepository() {
        apiService = RetrofitClient
                .getClient()
                .create(MandiApiService.class);
    }

    public void fetchMandis(String commodity,
                            RepositoryCallback callback) {

        Log.d("API_KEY", "Using key = " + BuildConfig.DATA_GOV_API_KEY);

        apiService.getMandiPrices(
                BuildConfig.DATA_GOV_API_KEY,
                "json",
                100,
                commodity
        ).enqueue(new Callback<ApiResponse>() {

            @Override
            public void onResponse(Call<ApiResponse> call,
                                   Response<ApiResponse> response) {

                Log.d("MANDI_API", "HTTP Code = " + response.code());

                if (!response.isSuccessful()) {

                    try {
                        if (response.errorBody() != null) {
                            Log.d("MANDI_API",
                                    response.errorBody().string());
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }

                    callback.onFailure("HTTP Error : " + response.code());
                    return;
                }

                ApiResponse apiResponse = response.body();

                if (apiResponse == null) {
                    callback.onFailure("Response body is null");
                    return;
                }

                if (apiResponse.getRecords() == null) {
                    callback.onFailure("Records are null");
                    return;
                }

                Log.d("MANDI_API",
                        "Records Count = " + apiResponse.getRecords().size());

                List<Mandi> mandiList = new ArrayList<>();

                Random random = new Random();

                for (MandiResponse item : apiResponse.getRecords()) {

                    Mandi mandi = new Mandi();

                    mandi.setState(item.getState());
                    mandi.setDistrict(item.getDistrict());
                    mandi.setMandiName(item.getMarket());

                    mandi.setCropPrice(item.getModalPriceAsDouble());

                    // Demo coordinates
                    mandi.setLatitude(20 + random.nextDouble() * 10);
                    mandi.setLongitude(75 + random.nextDouble() * 10);

                    // Demo transport cost
                    mandi.setTransportCost(
                            500 + random.nextInt(2000));

                    // Net profit
                    mandi.setNetProfit(
                            mandi.getCropPrice()
                                    - mandi.getTransportCost());

                    // -----------------------------
                    // Phone Number (Demo)
                    // -----------------------------

                    String phone;

                    switch (item.getMarket().trim()) {

                        case "Koyambedu":
                            phone = "9840012345";
                            break;

                        case "Vashi":
                            phone = "9820012345";
                            break;

                        case "Azadpur":
                            phone = "9810012345";
                            break;

                        case "Singanallur(Uzhavar Sandhai)":
                            phone = "9876543210";
                            break;

                        case "Aralamoodu":
                            phone = "9437123456";
                            break;

                        default:
                            // Random 10-digit demo number
                            phone = "9" + (100000000 + random.nextInt(900000000));
                            break;
                    }

                    mandi.setPhoneNumber(phone);

                    mandiList.add(mandi);
                }

                callback.onSuccess(mandiList);
            }

            @Override
            public void onFailure(Call<ApiResponse> call,
                                  Throwable t) {

                callback.onFailure(
                        t.getMessage() == null
                                ? "Unknown Error"
                                : t.getMessage());
            }
        });
    }
}