package com.arindam.aifarmerassistant.fertilizer;

import com.arindam.aifarmerassistant.BaseActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.cardview.widget.CardView;

import com.arindam.aifarmerassistant.R;
import com.google.android.material.button.MaterialButton;

import java.util.List;

public class FertilizerActivity extends BaseActivity {

    private Spinner spCrop;
    private Spinner spStage;
    private Spinner spDisease;

    private EditText etArea;

    private MaterialButton btnRecommend;

    private CardView cardResult;

    private TextView tvFertilizer;
    private TextView tvDosage;
    private TextView tvOrganic;
    private TextView tvCost;
    private TextView tvMethod;
    private TextView tvPrecaution;

    private FertilizerRepository repository;
    private FertilizerCalculator calculator;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fertilizer);

        initializeViews();

        repository = new FertilizerRepository();
        calculator = new FertilizerCalculator();

        setupSpinners();

        btnRecommend.setOnClickListener(v -> showRecommendation());
    }

    private void initializeViews() {

        spCrop = findViewById(R.id.spCrop);
        spStage = findViewById(R.id.spStage);
        spDisease = findViewById(R.id.spDisease);

        etArea = findViewById(R.id.etArea);

        btnRecommend = findViewById(R.id.btnRecommend);

        cardResult = findViewById(R.id.cardResult);

        tvFertilizer = findViewById(R.id.tvFertilizer);
        tvDosage = findViewById(R.id.tvDosage);
        tvOrganic = findViewById(R.id.tvOrganic);
        tvCost = findViewById(R.id.tvCost);
        tvMethod = findViewById(R.id.tvMethod);
        tvPrecaution = findViewById(R.id.tvPrecaution);
    }

    private void setupSpinners() {

        String[] crops = {
                "Rice",
                "Wheat",
                "Tomato",
                "Potato"
        };

        String[] stages = {
                "Vegetative",
                "Tillering",
                "Flowering"
        };

        String[] diseases = {
                "Brown Spot",
                "Rust",
                "Late Blight",
                "Early Blight"
        };

        spCrop.setAdapter(new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                crops));

        spStage.setAdapter(new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                stages));

        spDisease.setAdapter(new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                diseases));
    }

    private void showRecommendation() {

        String crop = spCrop.getSelectedItem().toString();
        String stage = spStage.getSelectedItem().toString();
        String disease = spDisease.getSelectedItem().toString();

        double area = 1;

        try {
            area = Double.parseDouble(etArea.getText().toString());
        } catch (Exception ignored) {
        }

        List<Fertilizer> list = repository.getRecommendations();

        for (Fertilizer fertilizer : list) {

            if (fertilizer.getCropName().equalsIgnoreCase(crop)
                    && fertilizer.getGrowthStage().equalsIgnoreCase(stage)) {

                cardResult.setVisibility(View.VISIBLE);

                tvFertilizer.setText("🌱 " + fertilizer.getFertilizerName());

                tvDosage.setText(
                        "Dosage : " + fertilizer.getDosage());

                tvOrganic.setText(
                        "Organic : " + fertilizer.getOrganicAlternative());

                double totalCost =
                        calculator.calculateCost(
                                fertilizer.getEstimatedCost(),
                                area);

                tvCost.setText(
                        "Estimated Cost : ₹" + totalCost);

                tvMethod.setText(
                        "Application : "
                                + fertilizer.getApplicationMethod());

                tvPrecaution.setText(
                        "Precautions : "
                                + fertilizer.getPrecautions());

                return;
            }
        }

        cardResult.setVisibility(View.GONE);
    }
}