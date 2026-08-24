package com.arindam.aifarmerassistant.profile;

import com.arindam.aifarmerassistant.BaseActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;


import com.arindam.aifarmerassistant.R;
import com.arindam.aifarmerassistant.auth.LoginActivity;
import com.bumptech.glide.Glide;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

public class FarmerProfileActivity extends BaseActivity {

    private ImageView imgProfile;

    private TextView txtName;
    private TextView txtEmail;
    private TextView txtPhone;

    private Button btnEdit;

    private FirebaseFirestore db;
    private FirebaseAuth auth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_farmer_profile);

        setTitle(com.arindam.aifarmerassistant.TranslationManager.translate(
                "Farmer Profile",
                com.arindam.aifarmerassistant.LocaleHelper.getLanguage(this)));

        imgProfile = findViewById(R.id.imgProfile);

        txtName = findViewById(R.id.txtName);
        txtEmail = findViewById(R.id.txtEmail);
        txtPhone = findViewById(R.id.txtPhone);

        btnEdit = findViewById(R.id.btnEdit);

        db = FirebaseFirestore.getInstance();
        auth = FirebaseAuth.getInstance();

        btnEdit.setOnClickListener(v -> {

            startActivity(
                    new Intent(
                            FarmerProfileActivity.this,
                            EditProfileActivity.class
                    ));

        });

    }

    @Override
    protected void onResume() {
        super.onResume();

        loadProfile();
    }

    private void loadProfile() {

        if (auth.getCurrentUser() == null) {

            startActivity(
                    new Intent(
                            FarmerProfileActivity.this,
                            LoginActivity.class));

            finish();
            return;
        }

        String uid = auth.getCurrentUser().getUid();

        db.collection("farmers")
                .document(uid)
                .get()
                .addOnSuccessListener(document -> {

                    if (!document.exists())
                        return;

                    txtName.setText(document.getString("name"));
                    txtEmail.setText(document.getString("email"));
                    txtPhone.setText(document.getString("phone"));

                    String image =
                            document.getString("profileImage");

                    if (image != null && !image.isEmpty()) {

                        Glide.with(this)
                                .load(image)
                                .centerCrop()
                                .into(imgProfile);

                    }

                })
                .addOnFailureListener(e ->

                        Toast.makeText(
                                this,
                                e.getMessage(),
                                Toast.LENGTH_LONG
                        ).show()

                );

    }

}