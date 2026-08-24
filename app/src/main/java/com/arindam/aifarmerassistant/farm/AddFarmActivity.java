package com.arindam.aifarmerassistant.farm;

import com.arindam.aifarmerassistant.BaseActivity;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;


import com.arindam.aifarmerassistant.R;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;
import android.Manifest;
import android.content.pm.PackageManager;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.core.content.ContextCompat;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.location.LocationSettingsResponse;
import com.google.android.gms.common.api.ResolvableApiException;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.location.SettingsClient;
import com.google.android.material.button.MaterialButton;
import android.annotation.SuppressLint;
import android.location.Location;

import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.firebase.auth.FirebaseAuth;
import android.net.Uri;
import android.widget.ImageView;
import android.view.View;
import com.arindam.aifarmerassistant.cloudinary.CloudinaryApi;
import com.arindam.aifarmerassistant.cloudinary.CloudinaryResponse;
import com.arindam.aifarmerassistant.utils.FileUtils;

import java.io.File;
import java.io.IOException;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;

public class AddFarmActivity extends BaseActivity {

    private ImageView imgFarm;


    private MaterialButton btnChooseImage;

    private Uri imageUri;


    private ActivityResultLauncher<String> imagePicker;
    private FusedLocationProviderClient fusedLocationClient;

    private ActivityResultLauncher<String> locationPermissionLauncher;
    private EditText etFarmName;
    private EditText etCrop;
    private EditText etArea;
    private EditText etSoil;
    private EditText etIrrigation;
    private EditText etLatitude;
    private EditText etLongitude;
    private String uploadedImageUrl = "";

    private Button btnLocation;
    private Button btnSaveFarm;

    private FirebaseFirestore db;

    // Edit mode variables
    private String mode;
    private String farmId;
    private Button btnCurrentLocation;
    private static final int REQUEST_LOCATION_SETTINGS = 7101;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_farm);

        if (FirebaseAuth.getInstance().getCurrentUser() == null) {

            Toast.makeText(
                    this,
                    "AddFarmActivity : UID = NULL",
                    Toast.LENGTH_LONG
            ).show();

        } else {

            Toast.makeText(
                    this,
                    "AddFarmActivity : UID = "
                            + FirebaseAuth.getInstance()
                            .getCurrentUser()
                            .getUid(),
                    Toast.LENGTH_LONG
            ).show();

        }

        fusedLocationClient =
                LocationServices.getFusedLocationProviderClient(this);

        locationPermissionLauncher =
                registerForActivityResult(
                        new ActivityResultContracts.RequestPermission(),
                        isGranted -> {

                            if (isGranted) {

                                getCurrentLocation();

                            } else {

                                Toast.makeText(
                                        this,
                                        "Location permission denied",
                                        Toast.LENGTH_SHORT
                                ).show();

                            }

                        });


        setTitle("Add Farm");

        db = FirebaseFirestore.getInstance();

        // Get data from Intent
        mode = getIntent().getStringExtra("mode");
        farmId = getIntent().getStringExtra("farmId");

        etFarmName = findViewById(R.id.etFarmName);
        imgFarm = findViewById(R.id.imgFarm);
        btnChooseImage = findViewById(R.id.btnChooseImage);
        imagePicker =
                registerForActivityResult(
                        new ActivityResultContracts.GetContent(),
                        uri -> {

                            if (uri != null) {

                                imageUri = uri;

                                imgFarm.setImageURI(uri);

                            }

                        });

        btnChooseImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Toast.makeText(
                        AddFarmActivity.this,
                        "CLICK WORKING",
                        Toast.LENGTH_LONG
                ).show();

                imagePicker.launch("image/*");
            }
        });
        etCrop = findViewById(R.id.etCrop);
        etArea = findViewById(R.id.etArea);
        etSoil = findViewById(R.id.etSoil);
        etIrrigation = findViewById(R.id.etIrrigation);
        etLatitude = findViewById(R.id.etLatitude);
        etLongitude = findViewById(R.id.etLongitude);

        btnLocation = findViewById(R.id.btnLocation);
        btnSaveFarm = findViewById(R.id.btnSaveFarm);
        btnCurrentLocation = findViewById(R.id.btnCurrentLocation);
        btnCurrentLocation.setOnClickListener(v -> requestCurrentLocation());
        btnLocation.setOnClickListener(v -> {

            btnCurrentLocation.performClick();

        });

        btnSaveFarm.setOnClickListener(v -> {

            if (imageUri != null) {
                uploadImageToCloudinary();
            } else {
                saveFarm();
            }

        });
        // If opened for editing, load farm details
        if ("edit".equals(mode) && farmId != null) {

            setTitle("Edit Farm");
            btnSaveFarm.setText("Update Farm");

            loadFarmDetails();
        }

    }
    private void loadFarmDetails() {

        String uid = com.google.firebase.auth.FirebaseAuth
                .getInstance()
                .getCurrentUser() == null
                ? null
                : com.google.firebase.auth.FirebaseAuth
                .getInstance()
                .getCurrentUser()
                .getUid();

        Toast.makeText(
                this,
                "UID = " + uid,
                Toast.LENGTH_LONG
        ).show();

        if (uid == null || farmId == null) {
            Toast.makeText(
                    this,
                    "Unable to load farm details",
                    Toast.LENGTH_SHORT
            ).show();
            finish();
            return;
        }

        db.collection("farmers")
                .document(uid)
                .collection("farms")
                .document(farmId)
                .get()
                .addOnSuccessListener(documentSnapshot -> {

                    if (!documentSnapshot.exists()) {

                        Toast.makeText(
                                AddFarmActivity.this,
                                "Farm not found",
                                Toast.LENGTH_SHORT
                        ).show();

                        finish();
                        return;
                    }

                    etFarmName.setText(documentSnapshot.getString("farmName"));
                    etCrop.setText(documentSnapshot.getString("crop"));
                    etArea.setText(documentSnapshot.getString("area"));
                    etSoil.setText(documentSnapshot.getString("soil"));
                    etIrrigation.setText(documentSnapshot.getString("irrigation"));

                    Double latitude = documentSnapshot.getDouble("latitude");
                    Double longitude = documentSnapshot.getDouble("longitude");

                    if (latitude != null) {
                        etLatitude.setText(String.valueOf(latitude));
                    }

                    if (longitude != null) {
                        etLongitude.setText(String.valueOf(longitude));
                    }

                })
                .addOnFailureListener(e ->

                        Toast.makeText(
                                AddFarmActivity.this,
                                e.getMessage(),
                                Toast.LENGTH_LONG
                        ).show()

                );

    }

    private void requestCurrentLocation() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {
            locationPermissionLauncher.launch(Manifest.permission.ACCESS_FINE_LOCATION);
            return;
        }

        LocationRequest request = LocationRequest.create()
                .setPriority(com.google.android.gms.location.Priority.PRIORITY_HIGH_ACCURACY)
                .setInterval(10000)
                .setFastestInterval(5000);

        LocationSettingsRequest settingsRequest = new LocationSettingsRequest.Builder()
                .addLocationRequest(request)
                .setAlwaysShow(true)
                .build();

        SettingsClient settingsClient = LocationServices.getSettingsClient(this);
        settingsClient.checkLocationSettings(settingsRequest)
                .addOnSuccessListener(this, result -> getCurrentLocation())
                .addOnFailureListener(this, error -> {
                    if (error instanceof ResolvableApiException) {
                        try {
                            ((ResolvableApiException) error).startResolutionForResult(
                                    AddFarmActivity.this, REQUEST_LOCATION_SETTINGS);
                        } catch (Exception ignored) {
                            Toast.makeText(this,
                                    "Please turn on Location to detect your farm location.",
                                    Toast.LENGTH_LONG).show();
                        }
                    } else {
                        Toast.makeText(this,
                                "Please turn on Location in device settings.",
                                Toast.LENGTH_LONG).show();
                    }
                });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, android.content.Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_LOCATION_SETTINGS
                && resultCode == RESULT_OK
                && ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                    == PackageManager.PERMISSION_GRANTED) {
            getCurrentLocation();
        }
    }

    @SuppressLint("MissingPermission")
    private void getCurrentLocation() {

        fusedLocationClient
                .getCurrentLocation(
                        com.google.android.gms.location.Priority.PRIORITY_HIGH_ACCURACY,
                        new CancellationTokenSource().getToken()
                )
                .addOnSuccessListener(location -> {

                    if (location == null) {

                        Toast.makeText(
                                AddFarmActivity.this,
                                "Unable to get current location",
                                Toast.LENGTH_SHORT
                        ).show();

                        return;
                    }

                    etLatitude.setText(
                            String.valueOf(location.getLatitude())
                    );

                    etLongitude.setText(
                            String.valueOf(location.getLongitude())
                    );

                    Toast.makeText(
                            AddFarmActivity.this,
                            "Location detected successfully",
                            Toast.LENGTH_SHORT
                    ).show();

                })
                .addOnFailureListener(e ->

                        Toast.makeText(
                                AddFarmActivity.this,
                                e.getMessage(),
                                Toast.LENGTH_LONG
                        ).show()

                );

    }
    private void saveFarm() {

        String farmName = etFarmName.getText().toString().trim();
        String crop = etCrop.getText().toString().trim();
        String area = etArea.getText().toString().trim();
        String soil = etSoil.getText().toString().trim();
        String irrigation = etIrrigation.getText().toString().trim();
        String latitudeText = etLatitude.getText().toString().trim();
        String longitudeText = etLongitude.getText().toString().trim();

        if (TextUtils.isEmpty(farmName)) {
            etFarmName.setError("Enter farm name");
            etFarmName.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(crop)) {
            etCrop.setError("Enter crop name");
            etCrop.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(area)) {
            etArea.setError("Enter farm area");
            etArea.requestFocus();
            return;
        }

        FarmRepository repository = new FarmRepository();
        String uid = repository.getUid();

        Toast.makeText(
                this,
                "UID = " + uid,
                Toast.LENGTH_LONG
        ).show();

        if (uid == null) {
            return;
        }

        double latitude = 0;
        double longitude = 0;

        try {

            if (!latitudeText.isEmpty()) {
                latitude = Double.parseDouble(latitudeText);
            }

            if (!longitudeText.isEmpty()) {
                longitude = Double.parseDouble(longitudeText);
            }

        } catch (NumberFormatException e) {

            Toast.makeText(
                    this,
                    "Invalid latitude or longitude",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        Map<String, Object> farm = new HashMap<>();

        farm.put("farmName", farmName);
        farm.put("crop", crop);
        farm.put("area", area);
        farm.put("soil", soil);
        farm.put("irrigation", irrigation);
        farm.put("latitude", latitude);
        farm.put("longitude", longitude);
        farm.put("imageUrl", uploadedImageUrl);

        // EDIT MODE
        if ("edit".equals(mode) && farmId != null) {

            db.collection("farmers")
                    .document(uid)
                    .collection("farms")
                    .document(farmId)
                    .set(farm)
                    .addOnSuccessListener(unused -> {

                        Toast.makeText(
                                AddFarmActivity.this,
                                "Farm Updated Successfully",
                                Toast.LENGTH_SHORT
                        ).show();

                        finish();

                    })
                    .addOnFailureListener(e ->

                            Toast.makeText(
                                    AddFarmActivity.this,
                                    e.getMessage(),
                                    Toast.LENGTH_LONG
                            ).show()

                    );

        }

        // ADD MODE
        else {

            db.collection("farmers")
                    .document(uid)
                    .collection("farms")
                    .add(farm)
                    .addOnSuccessListener(documentReference -> {

                        Toast.makeText(
                                AddFarmActivity.this,
                                "Farm Added Successfully",
                                Toast.LENGTH_SHORT
                        ).show();

                        finish();

                    })
                    .addOnFailureListener(e ->

                            Toast.makeText(
                                    AddFarmActivity.this,
                                    e.getMessage(),
                                    Toast.LENGTH_LONG
                            ).show()

                    );

        }

    }
    private void uploadImageToCloudinary() {

        if (imageUri == null) {
            saveFarm();
            return;
        }

        try {

            File imageFile = FileUtils.uriToFile(this, imageUri);

            RequestBody requestBody =
                    RequestBody.create(
                            imageFile,
                            MediaType.parse("image/*")
                    );

            MultipartBody.Part imagePart =
                    MultipartBody.Part.createFormData(
                            "file",
                            imageFile.getName(),
                            requestBody
                    );

            RequestBody uploadPreset =
                    RequestBody.create(
                            "profile_upload",
                            MultipartBody.FORM
                    );


            CloudinaryApi.getService()
                    .uploadImage(imagePart, uploadPreset)
                    .enqueue(new Callback<CloudinaryResponse>() {

                        @Override
                        public void onResponse(
                                Call<CloudinaryResponse> call,
                                Response<CloudinaryResponse> response) {

                            if (response.isSuccessful() && response.body() != null) {

                                uploadedImageUrl = response.body().getSecureUrl();

                                Toast.makeText(
                                        AddFarmActivity.this,
                                        "URL = " + uploadedImageUrl,
                                        Toast.LENGTH_LONG
                                ).show();

                                saveFarm();

                            } else {

                                try {

                                    Toast.makeText(
                                            AddFarmActivity.this,
                                            response.errorBody() != null
                                                    ? response.errorBody().string()
                                                    : "Unknown Error",
                                            Toast.LENGTH_LONG
                                    ).show();

                                } catch (Exception e) {

                                    Toast.makeText(
                                            AddFarmActivity.this,
                                            e.getMessage(),
                                            Toast.LENGTH_LONG
                                    ).show();

                                }

                            }
                        }
                        @Override
                        public void onFailure(
                                Call<CloudinaryResponse> call,
                                Throwable t) {

                            Toast.makeText(
                                    AddFarmActivity.this,
                                    "Upload Error : " + t.getMessage(),
                                    Toast.LENGTH_LONG
                            ).show();

                        }

                    });

        } catch (IOException e) {

            Toast.makeText(
                    this,
                    "Unable to read selected image",
                    Toast.LENGTH_LONG
            ).show();

        }

    }
}