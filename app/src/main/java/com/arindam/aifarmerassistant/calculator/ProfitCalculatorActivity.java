package com.arindam.aifarmerassistant.calculator;

import com.arindam.aifarmerassistant.BaseActivity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;


import com.arindam.aifarmerassistant.R;

public class ProfitCalculatorActivity extends BaseActivity {

    private EditText etSeed, etFertilizer, etLabour, etTransport, etSellingPrice;
    private Button btnCalculate;
    private TextView txtInvestment, txtProfit, txtROI;
    private Button btnReset;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profit_calculator);

        setTitle("Farm Expense & Profit Calculator");

        etSeed = findViewById(R.id.etSeed);
        etFertilizer = findViewById(R.id.etFertilizer);
        etLabour = findViewById(R.id.etLabour);
        etTransport = findViewById(R.id.etTransport);
        etSellingPrice = findViewById(R.id.etSellingPrice);

        btnCalculate = findViewById(R.id.btnCalculate);
        btnReset = findViewById(R.id.btnReset);

        txtInvestment = findViewById(R.id.txtInvestment);
        txtProfit = findViewById(R.id.txtProfit);
        txtROI = findViewById(R.id.txtROI);

        btnCalculate.setOnClickListener(v -> calculateProfit());
        btnReset.setOnClickListener(v -> {

            etSeed.setText("");
            etFertilizer.setText("");
            etLabour.setText("");
            etTransport.setText("");
            etSellingPrice.setText("");

            txtInvestment.setText("Total Investment : ₹0");
            txtProfit.setText("Profit : ₹0");
            txtROI.setText("ROI : 0%");
        });
    }

    private void calculateProfit() {

        if (etSeed.getText().toString().trim().isEmpty() ||
                etFertilizer.getText().toString().trim().isEmpty() ||
                etLabour.getText().toString().trim().isEmpty() ||
                etTransport.getText().toString().trim().isEmpty() ||
                etSellingPrice.getText().toString().trim().isEmpty()) {

            Toast.makeText(this,
                    "Please fill all fields",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        double seed = Double.parseDouble(etSeed.getText().toString());
        double fertilizer = Double.parseDouble(etFertilizer.getText().toString());
        double labour = Double.parseDouble(etLabour.getText().toString());
        double transport = Double.parseDouble(etTransport.getText().toString());
        double sellingPrice = Double.parseDouble(etSellingPrice.getText().toString());

        double investment = seed + fertilizer + labour + transport;

        double profit = sellingPrice - investment;

        double roi = (profit / investment) * 100;

        txtInvestment.setText("Total Investment : ₹ " + String.format("%.2f", investment));

        if (profit >= 0) {
            txtProfit.setText("Profit : ₹ " + String.format("%.2f", profit));
        } else {
            txtProfit.setText("Loss : ₹ " + String.format("%.2f", Math.abs(profit)));
        }

        txtROI.setText("ROI : " + String.format("%.2f", roi) + "%");
    }
}