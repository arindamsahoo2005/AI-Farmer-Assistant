package com.arindam.aifarmerassistant.farm;

import com.arindam.aifarmerassistant.BaseActivity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;

import com.arindam.aifarmerassistant.R;
import com.google.android.material.button.MaterialButton;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

public class FarmDetailsActivity extends BaseActivity {

    private TextView txtFarmName;
    private TextView txtCrop;
    private TextView txtArea;
    private TextView txtSoil;
    private TextView txtIrrigation;
    private TextView txtLatitude;
    private TextView txtLongitude;

    private MaterialButton btnOpenMap;
    private MaterialButton btnEdit;
    private MaterialButton btnDelete;

    private FirebaseFirestore db;
    private FirebaseAuth auth;

    private String farmId;

    private double latitude;
    private double longitude;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_farm_details);

        setTitle("Farm Details");

        txtFarmName = findViewById(R.id.txtFarmName);
        txtCrop = findViewById(R.id.txtCrop);
        txtArea = findViewById(R.id.txtArea);
        txtSoil = findViewById(R.id.txtSoil);
        txtIrrigation = findViewById(R.id.txtIrrigation);
        txtLatitude = findViewById(R.id.txtLatitude);
        txtLongitude = findViewById(R.id.txtLongitude);

        btnOpenMap = findViewById(R.id.btnOpenMap);
        btnEdit = findViewById(R.id.btnEdit);
        btnDelete = findViewById(R.id.btnDelete);

        db = FirebaseFirestore.getInstance();
        auth = FirebaseAuth.getInstance();

        farmId = getIntent().getStringExtra("farmId");

        if (farmId == null) {
            Toast.makeText(this,
                    "Farm not found",
                    Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        loadFarm();

        btnOpenMap.setOnClickListener(v -> openMap());

        btnEdit.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            FarmDetailsActivity.this,
                            AddFarmActivity.class);

            intent.putExtra("mode", "edit");
            intent.putExtra("farmId", farmId);

            startActivity(intent);

        });

        btnDelete.setOnClickListener(v -> deleteFarm());

    }

    private void loadFarm() {

        if (auth.getCurrentUser() == null)
            return;

        String uid = auth.getCurrentUser().getUid();

        db.collection("farmers")
                .document(uid)
                .collection("farms")
                .document(farmId)
                .get()
                .addOnSuccessListener(this::showFarm)
                .addOnFailureListener(e ->
                        Toast.makeText(
                                this,
                                e.getMessage(),
                                Toast.LENGTH_LONG
                        ).show());

    }

    private void showFarm(@NonNull DocumentSnapshot document) {

        if (!document.exists()) {
            Toast.makeText(this,
                    "Farm does not exist",
                    Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        txtFarmName.setText(document.getString("farmName"));
        txtCrop.setText("Crop : " + document.getString("crop"));
        txtArea.setText("Area : " + document.getString("area"));
        txtSoil.setText("Soil : " + document.getString("soil"));
        txtIrrigation.setText("Irrigation : " + document.getString("irrigation"));

        Double lat = document.getDouble("latitude");
        Double lng = document.getDouble("longitude");

        latitude = lat == null ? 0 : lat;
        longitude = lng == null ? 0 : lng;

        txtLatitude.setText("Latitude : " + latitude);
        txtLongitude.setText("Longitude : " + longitude);

    }

    private void openMap() {

        Uri uri = Uri.parse(
                "geo:" + latitude + "," + longitude +
                        "?q=" + latitude + "," + longitude);

        Intent intent =
                new Intent(Intent.ACTION_VIEW, uri);

        intent.setPackage("com.google.android.apps.maps");

        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        } else {
            startActivity(
                    new Intent(Intent.ACTION_VIEW, uri)
            );
        }

    }

    private void deleteFarm() {

        new AlertDialog.Builder(this)
                .setTitle("Delete Farm")
                .setMessage("Delete this farm permanently?")
                .setPositiveButton("Delete",
                        (dialog, which) -> {

                            String uid =
                                    auth.getCurrentUser().getUid();

                            db.collection("farmers")
                                    .document(uid)
                                    .collection("farms")
                                    .document(farmId)
                                    .delete()
                                    .addOnSuccessListener(unused -> {

                                        Toast.makeText(
                                                this,
                                                "Farm deleted",
                                                Toast.LENGTH_SHORT
                                        ).show();

                                        finish();

                                    });

                        })
                .setNegativeButton("Cancel", null)
                .show();

    }

    @Override
    protected void onResume() {
        super.onResume();
        loadFarm();
    }

}