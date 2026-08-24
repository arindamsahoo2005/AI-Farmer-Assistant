package com.arindam.aifarmerassistant.calendar;

import com.arindam.aifarmerassistant.BaseActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.cardview.widget.CardView;

import com.arindam.aifarmerassistant.R;
import com.google.android.material.button.MaterialButton;

import java.util.List;

public class CropCalendarActivity extends BaseActivity {

    private Spinner spCrop, spMonth;
    private MaterialButton btnShow;

    private CardView cardResult;

    private TextView tvStage;
    private TextView tvIrrigation;
    private TextView tvFertilizer;
    private TextView tvPest;
    private TextView tvHarvest;
    private TextView tvTip;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_crop_calendar);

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

        String[] crops = {
                "Rice",
                "Wheat",
                "Tomato",
                "Potato"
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

        spCrop.setAdapter(new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                crops));

        spMonth.setAdapter(new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                months));

        btnShow.setOnClickListener(v -> showCalendar());
    }

    private void showCalendar() {

        String crop = spCrop.getSelectedItem().toString();
        String month = spMonth.getSelectedItem().toString();

        CropCalendarRepository repository = new CropCalendarRepository();
        List<CropCalendar> data = repository.getCalendarData();

        for (CropCalendar item : data) {

            if (item.getCrop().equalsIgnoreCase(crop)
                    && item.getMonth().equalsIgnoreCase(month)) {

                cardResult.setVisibility(View.VISIBLE);

                tvStage.setText("🌱 Stage: " + item.getStage());

                tvIrrigation.setText("💧 Irrigation: "
                        + item.getIrrigation());

                tvFertilizer.setText("🌿 Fertilizer: "
                        + item.getFertilizer());

                tvPest.setText("🐛 Pest Alert: "
                        + item.getPestAlert());

                tvHarvest.setText("🌾 Harvest: "
                        + item.getHarvest());

                tvTip.setText("💡 Tip: "
                        + item.getTip());

                return;
            }
        }

        cardResult.setVisibility(View.VISIBLE);

        tvStage.setText("No calendar data found.");
        tvIrrigation.setText("");
        tvFertilizer.setText("");
        tvPest.setText("");
        tvHarvest.setText("");
        tvTip.setText("");
    }
}