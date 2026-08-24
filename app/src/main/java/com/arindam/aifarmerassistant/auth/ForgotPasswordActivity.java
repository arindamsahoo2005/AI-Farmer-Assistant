package com.arindam.aifarmerassistant.auth;

import com.arindam.aifarmerassistant.BaseActivity;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;


import com.arindam.aifarmerassistant.R;
import com.google.firebase.auth.FirebaseAuth;

public class ForgotPasswordActivity extends BaseActivity {

    private EditText etEmail;
    private Button btnResetPassword;
    private TextView txtBackToLogin;

    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);

        // Firebase
        mAuth = FirebaseAuth.getInstance();

        // Find views
        etEmail = findViewById(R.id.etEmail);
        btnResetPassword = findViewById(R.id.btnResetPassword);
        txtBackToLogin = findViewById(R.id.txtBackToLogin);

        // Send password reset email
        btnResetPassword.setOnClickListener(v -> sendPasswordResetEmail());

        // Back to Login
        txtBackToLogin.setOnClickListener(v -> finish());
    }

    private void sendPasswordResetEmail() {

        String email = etEmail.getText().toString().trim();

        // -----------------------------
        // EMAIL VALIDATION
        // -----------------------------

        if (TextUtils.isEmpty(email)) {
            etEmail.setError("Enter your email");
            etEmail.requestFocus();
            return;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.setError("Enter a valid email address");
            etEmail.requestFocus();
            return;
        }

        // -----------------------------
        // DISABLE BUTTON
        // -----------------------------

        btnResetPassword.setEnabled(false);
        btnResetPassword.setText("Sending...");

        // -----------------------------
        // FIREBASE PASSWORD RESET
        // -----------------------------

        mAuth.sendPasswordResetEmail(email)
                .addOnCompleteListener(task -> {

                    btnResetPassword.setEnabled(true);
                    btnResetPassword.setText("Send Reset Link");

                    if (task.isSuccessful()) {

                        Toast.makeText(
                                ForgotPasswordActivity.this,
                                "Password reset link sent to your email",
                                Toast.LENGTH_LONG
                        ).show();

                        etEmail.setText("");

                    } else {

                        String message;

                        if (task.getException() != null) {
                            message = task.getException().getMessage();
                        } else {
                            message = "Failed to send reset email";
                        }

                        Toast.makeText(
                                ForgotPasswordActivity.this,
                                message,
                                Toast.LENGTH_LONG
                        ).show();
                    }
                });
    }
}