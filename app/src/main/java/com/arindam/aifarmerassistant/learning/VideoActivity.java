package com.arindam.aifarmerassistant.learning;

import com.arindam.aifarmerassistant.BaseActivity;

import android.os.Bundle;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.arindam.aifarmerassistant.R;
import com.arindam.aifarmerassistant.learning.videos.VideoAdapter;
import com.arindam.aifarmerassistant.learning.videos.VideoRepository;

public class VideoActivity extends BaseActivity {

    private RecyclerView recyclerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_video);

        recyclerView = findViewById(R.id.videoRecyclerView);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Get category from previous screen
        String category = getIntent().getStringExtra("CATEGORY");

        if (category == null) {
            category = "🎥 Farming Videos";
        }

        // Load videos according to selected category
        VideoRepository repository = new VideoRepository();

        VideoAdapter adapter = new VideoAdapter(
                this,
                repository.getVideos(category)
        );

        recyclerView.setAdapter(adapter);

        // Show category name in ActionBar
        setTitle(category);
    }
}