package com.arindam.aifarmerassistant;

import android.os.Bundle;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.arindam.aifarmerassistant.database.DiseaseHistory;
import com.arindam.aifarmerassistant.database.HistoryRepository;

import java.util.List;
import java.util.concurrent.Executors;

public class HistoryActivity extends BaseActivity {
    private RecyclerView recyclerView;

    private HistoryAdapter adapter;

    private HistoryRepository repository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);

        recyclerView = findViewById(R.id.recyclerHistory);

        recyclerView.setLayoutManager(
                new LinearLayoutManager(this));

        repository = new HistoryRepository(this);
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadHistory();
    }

    private void loadHistory() {

        Executors.newSingleThreadExecutor().execute(() -> {

            List<DiseaseHistory> history =
                    repository.getAllHistory();

            runOnUiThread(() -> {

                adapter = new HistoryAdapter(history);

                recyclerView.setAdapter(adapter);

            });

        });

    }

}