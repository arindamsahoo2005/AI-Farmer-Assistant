package com.arindam.aifarmerassistant;

import com.arindam.aifarmerassistant.BaseActivity;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Location;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.arindam.aifarmerassistant.adapter.MandiAdapter;
import com.arindam.aifarmerassistant.repository.MandiRepository;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
public class MandiActivity extends BaseActivity {

    private static final int LOCATION_PERMISSION = 100;

    private TextView txtLocation;
    private TextView txtBestMandi;
    private TextView txtPrice;
    private TextView txtDistance;
    private TextView txtProfit;

    private Spinner spinnerCrop;

    private Button btnFindMandi;
    private Button btnNavigate;

    private RecyclerView recyclerMandi;

    private ProgressBar progressBar;

    private MandiAdapter adapter;

    private final List<Mandi> mandiList = new ArrayList<>();

    private FusedLocationProviderClient fusedLocationClient;

    private double userLatitude;
    private double userLongitude;

    private Mandi bestMandi;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);


        setContentView(R.layout.activity_mandi);

        txtLocation = findViewById(R.id.txtLocation);
        txtBestMandi = findViewById(R.id.txtBestMandi);
        txtPrice = findViewById(R.id.txtPrice);
        txtDistance = findViewById(R.id.txtDistance);
        txtProfit = findViewById(R.id.txtProfit);

        spinnerCrop = findViewById(R.id.spinnerCrop);

        btnFindMandi = findViewById(R.id.btnFindMandi);
        btnNavigate = findViewById(R.id.btnNavigate);

        progressBar = findViewById(R.id.progressBar);

        recyclerMandi = findViewById(R.id.recyclerMandi);

        adapter = new MandiAdapter(this, mandiList);

        recyclerMandi.setLayoutManager(
                new LinearLayoutManager(this)
        );

        recyclerMandi.setAdapter(adapter);

        fusedLocationClient =
                LocationServices.getFusedLocationProviderClient(this);

        setupCropSpinner();

        getCurrentLocation();

        btnFindMandi.setOnClickListener(v -> fetchMandis());

        btnNavigate.setOnClickListener(v -> openGoogleMaps());

    }

    private void setupCropSpinner() {

        String[] crops = {
                "Potato",
                "Rice",
                "Wheat",
                "Tomato",
                "Onion",
                "Maize",
                "Mustard",
                "Brinjal",
                "Cabbage",
                "Green Chilli"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                crops
        );

        spinnerCrop.setAdapter(adapter);
    }

    private void getCurrentLocation() {

        if (ActivityCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions(
                    this,
                    new String[]{
                            Manifest.permission.ACCESS_FINE_LOCATION,
                            Manifest.permission.ACCESS_COARSE_LOCATION
                    },
                    LOCATION_PERMISSION
            );

            return;
        }

        fusedLocationClient.getLastLocation()

                .addOnSuccessListener(location -> {

                    if (location != null) {

                        userLatitude = location.getLatitude();
                        userLongitude = location.getLongitude();

                        txtLocation.setText(
                                "Latitude : "
                                        + String.format("%.4f", userLatitude)
                                        + "\nLongitude : "
                                        + String.format("%.4f", userLongitude)
                        );

                    } else {

                        txtLocation.setText("Location not available");

                    }

                });

    }

    @Override
    public void onRequestPermissionsResult(
            int requestCode,
            @NonNull String[] permissions,
            @NonNull int[] grantResults) {

        super.onRequestPermissionsResult(
                requestCode,
                permissions,
                grantResults
        );

        if (requestCode == LOCATION_PERMISSION) {

            if (grantResults.length > 0 &&
                    grantResults[0] == PackageManager.PERMISSION_GRANTED) {

                getCurrentLocation();

            } else {

                Toast.makeText(
                        this,
                        "Location permission denied",
                        Toast.LENGTH_SHORT
                ).show();

            }

        }

    }

    private void fetchMandis() {

        progressBar.setVisibility(ProgressBar.VISIBLE);

        String crop = spinnerCrop.getSelectedItem().toString();

        MandiRepository repository = new MandiRepository();

        repository.fetchMandis(crop, new MandiRepository.RepositoryCallback() {

            @Override
            public void onSuccess(List<Mandi> list) {

                progressBar.setVisibility(ProgressBar.GONE);

                mandiList.clear();

                for (Mandi mandi : list) {

                    double distance = calculateDistance(

                            userLatitude,
                            userLongitude,

                            mandi.getLatitude(),
                            mandi.getLongitude()

                    );

                    mandi.setDistanceKm(distance);

                    mandiList.add(mandi);

                }

                Collections.sort(mandiList,
                        Comparator.comparingDouble(Mandi::getNetProfit)
                                .reversed());

                adapter.notifyDataSetChanged();

                showBestMandi();

            }

            @Override
            public void onFailure(String message) {

                progressBar.setVisibility(ProgressBar.GONE);

                Toast.makeText(
                        MandiActivity.this,
                        message,
                        Toast.LENGTH_LONG
                ).show();

            }

        });

    }

    private double calculateDistance(

            double lat1,
            double lon1,

            double lat2,
            double lon2

    ) {

        float[] results = new float[1];

        Location.distanceBetween(

                lat1,
                lon1,

                lat2,
                lon2,

                results

        );

        return results[0] / 1000.0;

    }

    private void showBestMandi() {

        if (mandiList.isEmpty()) {

            txtBestMandi.setText("No mandi found");

            return;
        }

        bestMandi = mandiList.get(0);

        txtBestMandi.setText(

                "Best Mandi : "
                        + bestMandi.getMandiName()

        );

        txtPrice.setText(

                "Price : ₹"
                        + bestMandi.getCropPrice()

        );

        txtDistance.setText(

                "Distance : "
                        + String.format("%.1f",
                        bestMandi.getDistanceKm())
                        + " km"

        );

        txtProfit.setText(

                "Profit : ₹"
                        + bestMandi.getNetProfit()

        );

    }

    private void openGoogleMaps() {

        if (bestMandi == null) {

            Toast.makeText(
                    this,
                    "Please find a mandi first.",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        Uri navigationUri = Uri.parse(
                "google.navigation:q="
                        + bestMandi.getLatitude()
                        + ","
                        + bestMandi.getLongitude()
        );

        Intent mapIntent = new Intent(
                Intent.ACTION_VIEW,
                navigationUri
        );

        mapIntent.setPackage("com.google.android.apps.maps");

        if (mapIntent.resolveActivity(getPackageManager()) != null) {

            startActivity(mapIntent);

        } else {

            Toast.makeText(
                    this,
                    "Google Maps is not installed.",
                    Toast.LENGTH_LONG
            ).show();

        }

    }
}