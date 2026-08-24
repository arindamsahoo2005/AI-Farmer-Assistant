package com.arindam.aifarmerassistant.profile;

import com.arindam.aifarmerassistant.BaseActivity;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;

import com.arindam.aifarmerassistant.R;
import com.arindam.aifarmerassistant.cloudinary.CloudinaryApi;
import com.arindam.aifarmerassistant.cloudinary.CloudinaryResponse;
import com.arindam.aifarmerassistant.utils.FileUtils;
import com.bumptech.glide.Glide;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class EditProfileActivity extends BaseActivity {

    private EditText etName;
    private EditText etPhone;
    private EditText etVillage;
    private EditText etDistrict;
    private EditText etState;
    private EditText etPrimaryCrop;
    private EditText etFarmSize;

    private Button btnChooseImage;
    private Button btnSave;

    private ImageView imgProfile;

    private Uri imageUri;

    private FirebaseFirestore db;
    private FirebaseAuth auth;

    private String uploadedImageUrl = "";

    private final ActivityResultLauncher<String> imagePicker =
            registerForActivityResult(
                    new ActivityResultContracts.GetContent(),
                    uri -> {
                        if (uri != null) {
                            imageUri = uri;
                            imgProfile.setImageURI(uri);
                        }
                    });
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_profile);

        setTitle("Edit Profile");

        db = FirebaseFirestore.getInstance();
        auth = FirebaseAuth.getInstance();

        etName = findViewById(R.id.etName);
        etPhone = findViewById(R.id.etPhone);
        etVillage = findViewById(R.id.etVillage);
        etDistrict = findViewById(R.id.etDistrict);
        etState = findViewById(R.id.etState);
        etPrimaryCrop = findViewById(R.id.etPrimaryCrop);
        etFarmSize = findViewById(R.id.etFarmSize);

        imgProfile = findViewById(R.id.imgProfile);

        btnChooseImage = findViewById(R.id.btnChooseImage);
        btnSave = findViewById(R.id.btnSave);
        btnChooseImage.setOnClickListener(v -> {

            Toast.makeText(
                    EditProfileActivity.this,
                    "Button Clicked",
                    Toast.LENGTH_SHORT
            ).show();

            imagePicker.launch("image/*");

        });

        btnSave.setOnClickListener(v ->
                uploadImageToCloudinary()
        );

        loadProfile();
    }
    private void loadProfile() {

        if (auth.getCurrentUser() == null) {

            Toast.makeText(
                    this,
                    "User not logged in",
                    Toast.LENGTH_SHORT
            ).show();

            finish();
            return;
        }

        String uid = auth.getCurrentUser().getUid();

        db.collection("farmers")
                .document(uid)
                .get()
                .addOnSuccessListener(document -> {

                    if (!document.exists()) {
                        return;
                    }

                    etName.setText(document.getString("name"));
                    etPhone.setText(document.getString("phone"));
                    etVillage.setText(document.getString("village"));
                    etDistrict.setText(document.getString("district"));
                    etState.setText(document.getString("state"));
                    etPrimaryCrop.setText(document.getString("primaryCrop"));
                    etFarmSize.setText(document.getString("farmSize"));

                    String imageUrl = document.getString("profileImage");

                    if (imageUrl != null && !imageUrl.isEmpty()) {

                        uploadedImageUrl = imageUrl;

                        Glide.with(EditProfileActivity.this)
                                .load(imageUrl)
                                .centerCrop()
                                .into(imgProfile);
                    }

                })
                .addOnFailureListener(e ->

                        Toast.makeText(
                                EditProfileActivity.this,
                                e.getMessage(),
                                Toast.LENGTH_LONG
                        ).show()

                );

    }
    private void uploadImageToCloudinary() {

        if (imageUri == null) {
            saveProfile();
            return;
        }

        try {

            File imageFile = FileUtils.uriToFile(this, imageUri);

            RequestBody requestBody = RequestBody.create(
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

                            if (response.isSuccessful()
                                    && response.body() != null
                                    && response.body().getSecureUrl() != null) {

                                uploadedImageUrl =
                                        response.body().getSecureUrl();

                                saveProfile();

                            } else {

                                Toast.makeText(
                                        EditProfileActivity.this,
                                        "Image upload failed",
                                        Toast.LENGTH_LONG
                                ).show();

                            }
                        }

                        @Override
                        public void onFailure(
                                Call<CloudinaryResponse> call,
                                Throwable t) {

                            Toast.makeText(
                                    EditProfileActivity.this,
                                    "Upload Error: " + t.getMessage(),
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
    private void saveProfile() {

        if (auth.getCurrentUser() == null) {

            Toast.makeText(
                    this,
                    "User not logged in",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        String name = etName.getText().toString().trim();

        if (TextUtils.isEmpty(name)) {

            etName.setError("Name is required");
            etName.requestFocus();
            return;
        }

        String uid = auth.getCurrentUser().getUid();

        Map<String, Object> profile = new HashMap<>();

        profile.put("name", name);
        profile.put("phone", etPhone.getText().toString().trim());
        profile.put("village", etVillage.getText().toString().trim());
        profile.put("district", etDistrict.getText().toString().trim());
        profile.put("state", etState.getText().toString().trim());
        profile.put("primaryCrop", etPrimaryCrop.getText().toString().trim());
        profile.put("farmSize", etFarmSize.getText().toString().trim());

        if (uploadedImageUrl != null && !uploadedImageUrl.isEmpty()) {
            profile.put("profileImage", uploadedImageUrl);
        }

        db.collection("farmers")
                .document(uid)
                .set(profile, com.google.firebase.firestore.SetOptions.merge())
                .addOnSuccessListener(unused -> {

                    Toast.makeText(
                            EditProfileActivity.this,
                            "Profile updated successfully",
                            Toast.LENGTH_SHORT
                    ).show();

                    finish();

                })
                .addOnFailureListener(e ->

                        Toast.makeText(
                                EditProfileActivity.this,
                                e.getMessage(),
                                Toast.LENGTH_LONG
                        ).show()

                );

    }

}