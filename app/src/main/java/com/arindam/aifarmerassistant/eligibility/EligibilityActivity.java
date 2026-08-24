package com.arindam.aifarmerassistant.eligibility;

import com.arindam.aifarmerassistant.BaseActivity;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.arindam.aifarmerassistant.R;

import java.util.List;

public class EligibilityActivity extends BaseActivity {

    private Spinner spinnerState;
    private Spinner spinnerLandType;
    private Spinner spinnerFarmSize;
    private Spinner spinnerCropType;
    private Spinner spinnerIncome;

    private TextView txtAIScore;
    private TextView txtRecommendation;

    private CheckBox checkAadhaar;
    private CheckBox checkBank;

    private Button btnCheck;

    private RecyclerView recyclerView;

    private EligibilityAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_eligibility);

        spinnerState = findViewById(R.id.spinnerState);
        spinnerLandType = findViewById(R.id.spinnerLandType);
        spinnerFarmSize = findViewById(R.id.spinnerFarmSize);
        spinnerCropType = findViewById(R.id.spinnerCropType);
        spinnerIncome = findViewById(R.id.spinnerIncome);

        txtAIScore = findViewById(R.id.txtAIScore);
        txtRecommendation = findViewById(R.id.txtRecommendation);

        checkAadhaar = findViewById(R.id.checkAadhaar);
        checkBank = findViewById(R.id.checkBank);

        btnCheck = findViewById(R.id.btnCheck);

        recyclerView = findViewById(R.id.recyclerEligibility);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        loadSpinners();

        btnCheck.setOnClickListener(v -> checkEligibility());
    }

    private void loadSpinners() {

        String[] states = {
                "West Bengal",
                "Odisha",
                "Jharkhand",
                "Bihar",
                "Assam",
                "Telangana",
                "Andhra Pradesh",
                "Karnataka"
        };

        spinnerState.setAdapter(new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                states));

        spinnerLandType.setAdapter(new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                new String[]{
                        "Owned",
                        "Leased"
                }));

        spinnerFarmSize.setAdapter(new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                new String[]{
                        "<2 Acres",
                        "2-5 Acres",
                        ">5 Acres"
                }));

        spinnerCropType.setAdapter(new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                new String[]{
                        "Rice",
                        "Wheat",
                        "Vegetables",
                        "Pulses",
                        "Cotton"
                }));

        spinnerIncome.setAdapter(new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                new String[]{
                        "<1 Lakh",
                        "1-3 Lakh",
                        ">3 Lakh"
                }));
    }

    private void checkEligibility() {

        FarmerProfile farmer = new FarmerProfile(
                spinnerState.getSelectedItem().toString(),
                spinnerLandType.getSelectedItem().toString(),
                spinnerFarmSize.getSelectedItem().toString(),
                spinnerCropType.getSelectedItem().toString(),
                spinnerIncome.getSelectedItem().toString(),
                checkAadhaar.isChecked(),
                checkBank.isChecked()
        );

        // AI Recommendation
        RecommendationEngine engine2 = new RecommendationEngine();
        AIRecommendation ai = engine2.generate(farmer);

        txtAIScore.setText(
                "AI Score : " +
                        ai.getScore() +
                        "%\n" +
                        ai.getLevel()
        );

        txtRecommendation.setText(
                ai.getRecommendation()
        );

        // Eligibility Results
        EligibilityEngine engine = new EligibilityEngine();

        List<EligibilityResult> results =
                engine.checkEligibility(farmer);

        adapter = new EligibilityAdapter(results);

        recyclerView.setAdapter(adapter);
    }
}