package com.arindam.aifarmerassistant.auth;

import com.arindam.aifarmerassistant.BaseActivity;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;


import com.arindam.aifarmerassistant.MainActivity;
import com.arindam.aifarmerassistant.R;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class SignupActivity extends BaseActivity {

    private EditText etName;
    private EditText etEmail;
    private EditText etPassword;
    private EditText etConfirmPassword;

    private Button btnSignup;

    private FirebaseAuth mAuth;
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_signup);

        // Firebase
        mAuth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        // Views
        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);

        btnSignup = findViewById(R.id.btnSignup);

        // Signup button
        btnSignup.setOnClickListener(v -> createAccount());
    }

    private void createAccount() {

        String name = etName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();
        String confirmPassword =
                etConfirmPassword.getText().toString().trim();

        // -----------------------------------
        // NAME VALIDATION
        // -----------------------------------

        if (TextUtils.isEmpty(name)) {
            etName.setError("Enter your name");
            etName.requestFocus();
            return;
        }

        // -----------------------------------
        // EMAIL VALIDATION
        // -----------------------------------

        if (TextUtils.isEmpty(email)) {
            etEmail.setError("Enter email");
            etEmail.requestFocus();
            return;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.setError("Enter a valid email");
            etEmail.requestFocus();
            return;
        }

        // -----------------------------------
        // PASSWORD VALIDATION
        // -----------------------------------

        if (TextUtils.isEmpty(password)) {
            etPassword.setError("Enter password");
            etPassword.requestFocus();
            return;
        }

        if (password.length() < 6) {
            etPassword.setError("Minimum 6 characters");
            etPassword.requestFocus();
            return;
        }

        if (!password.equals(confirmPassword)) {
            etConfirmPassword.setError("Passwords do not match");
            etConfirmPassword.requestFocus();
            return;
        }

        // -----------------------------------
        // DISABLE BUTTON
        // -----------------------------------

        btnSignup.setEnabled(false);
        btnSignup.setText("Creating Account...");

        // -----------------------------------
        // CREATE FIREBASE ACCOUNT
        // -----------------------------------

        mAuth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener(task -> {

                    if (!task.isSuccessful()) {

                        btnSignup.setEnabled(true);
                        btnSignup.setText("Sign Up");

                        String errorMessage =
                                task.getException() != null
                                        ? task.getException().getMessage()
                                        : "Registration failed";

                        Toast.makeText(
                                SignupActivity.this,
                                errorMessage,
                                Toast.LENGTH_LONG
                        ).show();

                        return;
                    }

                    // -----------------------------------
                    // GET USER
                    // -----------------------------------

                    FirebaseUser user = mAuth.getCurrentUser();

                    if (user == null) {

                        btnSignup.setEnabled(true);
                        btnSignup.setText("Sign Up");

                        Toast.makeText(
                                SignupActivity.this,
                                "Account created but user information was not found",
                                Toast.LENGTH_LONG
                        ).show();

                        return;
                    }

                    String uid = user.getUid();

                    // -----------------------------------
                    // CREATE FARMER PROFILE
                    // -----------------------------------

                    Map<String, Object> farmer =
                            new HashMap<>();

                    farmer.put("uid", uid);
                    farmer.put("name", name);
                    farmer.put("email", email);
                    farmer.put("language", "English");
                    farmer.put("farmCount", 0);
                    farmer.put(
                            "createdAt",
                            System.currentTimeMillis()
                    );

                    // -----------------------------------
                    // SAVE TO FIRESTORE
                    // -----------------------------------

                    db.collection("farmers")
                            .document(uid)
                            .set(farmer)
                            .addOnSuccessListener(unused -> {

                                Toast.makeText(
                                        SignupActivity.this,
                                        "Registration Successful",
                                        Toast.LENGTH_SHORT
                                ).show();

                                Intent intent =
                                        new Intent(
                                                SignupActivity.this,
                                                MainActivity.class
                                        );

                                intent.putExtra(
                                        "USER_UID",
                                        uid
                                );

                                startActivity(intent);

                                finish();
                            })
                            .addOnFailureListener(e -> {

                                btnSignup.setEnabled(true);
                                btnSignup.setText("Sign Up");

                                Toast.makeText(
                                        SignupActivity.this,
                                        "Profile save failed: "
                                                + e.getMessage(),
                                        Toast.LENGTH_LONG
                                ).show();
                            });
                });
    }
}