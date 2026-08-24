package com.arindam.aifarmerassistant;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TextView;

import com.google.android.material.button.MaterialButton;
import androidx.cardview.widget.CardView;

public class CropCalendarActivity extends BaseActivity {

    private Spinner spCrop, spMonth;
    private MaterialButton btnShow;
    private CardView cardResult;

    private TextView tvStage, tvIrrigation, tvFertilizer,
            tvPest, tvHarvest, tvTip;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_crop_calendar);

        initializeViews();
        loadSpinners();
        setupButton();
    }

    private void initializeViews() {

        spCrop = findViewById(R.id.spCrop);
        spMonth = findViewById(R.id.spMonth);
        btnShow = findViewById(R.id.btnShow);

        cardResult = findViewById(R.id.cardResult);

        tvStage = findViewById(R.id.tvStage);
        tvIrrigation = findViewById(R.id.tvIrrigation);
        tvFertilizer = findViewById(R.id.tvFertilizer);
        tvPest = findViewById(R.id.tvPest);
        tvHarvest = findViewById(R.id.tvHarvest);
        tvTip = findViewById(R.id.tvTip);
    }

    private void loadSpinners() {

        String[] crops = {
                "Rice",
                "Wheat",
                "Maize",
                "Potato",
                "Tomato",
                "Mustard"
        };

        String[] months = {
                "January",
                "February",
                "March",
                "April",
                "May",
                "June",
                "July",
                "August",
                "September",
                "October",
                "November",
                "December"
        };

        ArrayAdapter<String> cropAdapter =
                new ArrayAdapter<>(this,
                        android.R.layout.simple_spinner_dropdown_item,
                        crops);

        ArrayAdapter<String> monthAdapter =
                new ArrayAdapter<>(this,
                        android.R.layout.simple_spinner_dropdown_item,
                        months);

        spCrop.setAdapter(cropAdapter);
        spMonth.setAdapter(monthAdapter);
    }

    private void setupButton() {

        btnShow.setOnClickListener(v -> {

            String crop = spCrop.getSelectedItem().toString();
            String month = spMonth.getSelectedItem().toString();

            showCalendar(crop, month);

        });

    }

    private void showCalendar(String crop, String month) {

        cardResult.setVisibility(View.VISIBLE);

        tvStage.setText("🌾 Crop : " + crop + "\n📅 Month : " + month);

        switch (crop) {

            case "Rice":

                tvIrrigation.setText("💧 Irrigation : Maintain standing water 2–5 cm.");
                tvFertilizer.setText("🌱 Fertilizer : Apply Urea and Potash.");
                tvPest.setText("🐛 Pest : Monitor stem borer and leaf folder.");
                tvHarvest.setText("🌾 Harvest : 120–150 days after sowing.");
                tvTip.setText("💡 Tip : Avoid overwatering during ripening.");

                break;

            case "Wheat":

                tvIrrigation.setText("💧 Irrigation : Irrigate every 20–25 days.");
                tvFertilizer.setText("🌱 Fertilizer : Nitrogen split application.");
                tvPest.setText("🐛 Pest : Watch for aphids and rust disease.");
                tvHarvest.setText("🌾 Harvest : 110–130 days.");
                tvTip.setText("💡 Tip : Irrigate at flowering stage.");

                break;

            case "Maize":

                tvIrrigation.setText("💧 Irrigation : Every 7–10 days.");
                tvFertilizer.setText("🌱 Fertilizer : NPK 120:60:40.");
                tvPest.setText("🐛 Pest : Fall armyworm monitoring.");
                tvHarvest.setText("🌾 Harvest : 90–120 days.");
                tvTip.setText("💡 Tip : Keep field weed free.");

                break;

            case "Potato":

                tvIrrigation.setText("💧 Irrigation : Every 5–7 days.");
                tvFertilizer.setText("🌱 Fertilizer : High Potassium.");
                tvPest.setText("🐛 Pest : Late blight monitoring.");
                tvHarvest.setText("🌾 Harvest : 90–110 days.");
                tvTip.setText("💡 Tip : Avoid waterlogging.");

                break;

            case "Tomato":

                tvIrrigation.setText("💧 Irrigation : Every 4–6 days.");
                tvFertilizer.setText("🌱 Fertilizer : NPK + Micronutrients.");
                tvPest.setText("🐛 Pest : Fruit borer inspection.");
                tvHarvest.setText("🌾 Harvest : 75–90 days.");
                tvTip.setText("💡 Tip : Support plants with stakes.");

                break;

            case "Mustard":

                tvIrrigation.setText("💧 Irrigation : 2–3 irrigations only.");
                tvFertilizer.setText("🌱 Fertilizer : Nitrogen + Sulphur.");
                tvPest.setText("🐛 Pest : Mustard aphid monitoring.");
                tvHarvest.setText("🌾 Harvest : 110–130 days.");
                tvTip.setText("💡 Tip : Harvest when pods turn yellow.");

                break;

            default:

                tvIrrigation.setText("No Data");
                tvFertilizer.setText("No Data");
                tvPest.setText("No Data");
                tvHarvest.setText("No Data");
                tvTip.setText("No Data");
        }

    }

}