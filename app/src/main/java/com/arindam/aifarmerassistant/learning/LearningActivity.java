package com.arindam.aifarmerassistant.learning;

import com.arindam.aifarmerassistant.BaseActivity;

import android.os.Bundle;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.arindam.aifarmerassistant.R;

public class LearningActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_learning);

        RecyclerView recyclerView =
                findViewById(R.id.recyclerLearning);

        recyclerView.setLayoutManager(
                new LinearLayoutManager(this));

        LearningRepository repository =
                new LearningRepository();

        LearningAdapter adapter =
                new LearningAdapter(repository.getItems());

        recyclerView.setAdapter(adapter);
    }
}