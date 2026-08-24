package com.arindam.aifarmerassistant.farm;

import com.arindam.aifarmerassistant.BaseActivity;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;

import com.arindam.aifarmerassistant.R;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class EditFarmActivity extends BaseActivity {

    private EditText etFarmName;
    private EditText etCrop;
    private EditText etArea;
    private EditText etSoil;
    private EditText etIrrigation;
    private EditText etLatitude;
    private EditText etLongitude;

    private Button btnSave;

    private FirebaseFirestore firestore;
    private FirebaseAuth auth;

    private String farmId;
    private String uid;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_farm);

        firestore = FirebaseFirestore.getInstance();
        auth = FirebaseAuth.getInstance();

        uid = auth.getCurrentUser().getUid();

        etFarmName = findViewById(R.id.etFarmName);
        etCrop = findViewById(R.id.etCrop);
        etArea = findViewById(R.id.etArea);
        etSoil = findViewById(R.id.etSoil);
        etIrrigation = findViewById(R.id.etIrrigation);
        etLatitude = findViewById(R.id.etLatitude);
        etLongitude = findViewById(R.id.etLongitude);

        btnSave = findViewById(R.id.btnSaveFarm);

        farmId = getIntent().getStringExtra("farmId");

        loadFarmDetails();

        btnSave.setOnClickListener(v -> updateFarm());
    }

    private void loadFarmDetails() {

        firestore.collection("farmers")
                .document(uid)
                .collection("farms")
                .document(farmId)
                .get()
                .addOnSuccessListener(documentSnapshot -> {

                    if (documentSnapshot.exists()) {

                        etFarmName.setText(documentSnapshot.getString("farmName"));
                        etCrop.setText(documentSnapshot.getString("crop"));
                        etArea.setText(documentSnapshot.getString("area"));
                        etSoil.setText(documentSnapshot.getString("soil"));
                        etIrrigation.setText(documentSnapshot.getString("irrigation"));
                        etLatitude.setText(documentSnapshot.getString("latitude"));
                        etLongitude.setText(documentSnapshot.getString("longitude"));

                    }

                });

    }

    private void updateFarm() {

        String farmName = etFarmName.getText().toString().trim();
        String crop = etCrop.getText().toString().trim();
        String area = etArea.getText().toString().trim();
        String soil = etSoil.getText().toString().trim();
        String irrigation = etIrrigation.getText().toString().trim();
        String latitude = etLatitude.getText().toString().trim();
        String longitude = etLongitude.getText().toString().trim();

        if (TextUtils.isEmpty(farmName)) {

            etFarmName.setError("Required");
            return;

        }

        Map<String, Object> map = new HashMap<>();

        map.put("farmName", farmName);
        map.put("crop", crop);
        map.put("area", area);
        map.put("soil", soil);
        map.put("irrigation", irrigation);
        map.put("latitude", latitude);
        map.put("longitude", longitude);

        firestore.collection("farmers")
                .document(uid)
                .collection("farms")
                .document(farmId)
                .update(map)
                .addOnSuccessListener(unused -> {

                    Toast.makeText(
                            EditFarmActivity.this,
                            "Farm Updated Successfully",
                            Toast.LENGTH_SHORT
                    ).show();

                    finish();

                })
                .addOnFailureListener(e -> Toast.makeText(
                        EditFarmActivity.this,
                        e.getMessage(),
                        Toast.LENGTH_LONG
                ).show());

    }

}