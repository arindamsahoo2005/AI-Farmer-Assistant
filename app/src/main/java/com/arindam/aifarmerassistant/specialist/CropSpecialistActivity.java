package com.arindam.aifarmerassistant.specialist;

import com.arindam.aifarmerassistant.BaseActivity;

import android.os.Bundle;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.arindam.aifarmerassistant.R;

public class CropSpecialistActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_crop_specialist);

        RecyclerView recyclerView = findViewById(R.id.recyclerSpecialist);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        SpecialistRepository repository = new SpecialistRepository();

        CropSpecialistAdapter adapter =
                new CropSpecialistAdapter(
                        this,
                        repository.getSpecialists());

        recyclerView.setAdapter(adapter);
    }
}