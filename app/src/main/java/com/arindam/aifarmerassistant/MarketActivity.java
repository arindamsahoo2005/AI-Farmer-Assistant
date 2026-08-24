package com.arindam.aifarmerassistant;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.arindam.aifarmerassistant.market.MarketAdapter;
import com.arindam.aifarmerassistant.market.MarketApi;
import com.arindam.aifarmerassistant.market.MarketItem;
import com.arindam.aifarmerassistant.market.MarketResponse;
import com.arindam.aifarmerassistant.market.MarketService;
import com.arindam.aifarmerassistant.market.RetrofitMarketClient;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MarketActivity extends BaseActivity {
    private EditText edtCrop;
    private Button btnSearch;
    private RecyclerView recyclerMarket;
    private ProgressBar progressBar;
    private TextView txtEmpty;

    private MarketAdapter adapter;
    private final List<MarketItem> marketList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_market);

        edtCrop = findViewById(R.id.edtCrop);
        btnSearch = findViewById(R.id.btnSearch);
        recyclerMarket = findViewById(R.id.recyclerMarket);
        progressBar = findViewById(R.id.progressBar);
        txtEmpty = findViewById(R.id.txtEmpty);

        adapter = new MarketAdapter(marketList);
        recyclerMarket.setLayoutManager(new LinearLayoutManager(this));
        recyclerMarket.setAdapter(adapter);
        recyclerMarket.setHasFixedSize(true);
        txtEmpty.setVisibility(View.GONE);

        btnSearch.setOnClickListener(v -> {
            String crop = edtCrop.getText().toString().trim();
            if (crop.isEmpty()) {
                edtCrop.setError("Enter crop name");
                return;
            }
            loadMarketPrices(crop);
        });
    }

    private void loadMarketPrices(String crop) {
        // The data.gov.in resource requires a user API key. Do not send an empty key
        // because the server responds with HTTP 400 / Authorization field missing.
        if (!MarketApi.isConfigured()) {
            showError(
                    "Market API key is not configured.\n\n" +
                    "Add this line to the project's local.properties file:\n" +
                    "DATA_GOV_API_KEY=YOUR_KEY_FROM_DATA.GOV.IN\n\n" +
                    "Then Sync Project and Run again."
            );
            return;
        }

        progressBar.setVisibility(View.VISIBLE);
        txtEmpty.setVisibility(View.GONE);
        btnSearch.setEnabled(false);

        MarketService service = RetrofitMarketClient.getClient().create(MarketService.class);
        Call<MarketResponse> call = service.getMarketPrices(
                MarketApi.API_KEY,
                "json",
                50,
                0,
                crop
        );

        call.enqueue(new Callback<MarketResponse>() {
            @Override
            public void onResponse(Call<MarketResponse> call, Response<MarketResponse> response) {
                progressBar.setVisibility(View.GONE);
                btnSearch.setEnabled(true);

                if (response.isSuccessful() && response.body() != null) {
                    List<MarketItem> records = response.body().getRecords();
                    marketList.clear();
                    if (records != null) {
                        marketList.addAll(records);
                    }
                    adapter.notifyDataSetChanged();

                    if (marketList.isEmpty()) {
                        txtEmpty.setVisibility(View.VISIBLE);
                        txtEmpty.setText("No mandi price data found for \"" + crop + "\".");
                    } else {
                        txtEmpty.setVisibility(View.GONE);
                        recyclerMarket.smoothScrollToPosition(0);
                    }
                    return;
                }

                String message = "Market API error: HTTP " + response.code();
                if (response.code() == 400) {
                    message += "\nThe API rejected the request. Check that DATA_GOV_API_KEY is valid and not empty.";
                } else if (response.code() == 401 || response.code() == 403) {
                    message += "\nThe API key is missing, invalid, or not permitted for this resource.";
                }
                showError(message);
            }

            @Override
            public void onFailure(Call<MarketResponse> call, Throwable t) {
                progressBar.setVisibility(View.GONE);
                btnSearch.setEnabled(true);
                String detail = t.getMessage();
                if (detail == null || detail.trim().isEmpty()) detail = "Network request failed.";
                showError("Unable to load mandi prices.\n" + detail);
            }
        });
    }

    private void showError(String message) {
        progressBar.setVisibility(View.GONE);
        btnSearch.setEnabled(true);
        txtEmpty.setVisibility(View.VISIBLE);
        txtEmpty.setText(message);
        Toast.makeText(this, message, Toast.LENGTH_LONG).show();
    }
}
