package com.arindam.aifarmerassistant.auth;

import com.arindam.aifarmerassistant.BaseActivity;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.credentials.Credential;
import androidx.credentials.CredentialManager;
import androidx.credentials.CustomCredential;
import androidx.credentials.GetCredentialRequest;
import androidx.credentials.GetCredentialResponse;

import com.arindam.aifarmerassistant.MainActivity;
import com.arindam.aifarmerassistant.R;
import com.google.android.libraries.identity.googleid.GetGoogleIdOption;
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential;
import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.GoogleAuthProvider;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

import static com.google.android.libraries.identity.googleid.GoogleIdTokenCredential.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL;

public class LoginActivity extends BaseActivity {

    // ------------------------------------------------
    // UI
    // ------------------------------------------------

    private EditText etEmail;
    private EditText etPassword;

    private Button btnLogin;
    private Button btnGoogle;

    private TextView txtForgot;
    private TextView txtSignup;

    // ------------------------------------------------
    // Firebase
    // ------------------------------------------------

    private FirebaseAuth mAuth;
    private FirebaseFirestore db;

    // ------------------------------------------------
    // Google Credential Manager
    // ------------------------------------------------

    private CredentialManager credentialManager;

    @Override
    protected void onStart() {
        super.onStart();

        // LoginActivity must never be shown for an authenticated user.
        // This also handles cases where Android restores the activity/task.
        if (FirebaseAuth.getInstance().getCurrentUser() != null) {
            Intent intent = new Intent(this, MainActivity.class);
            intent.setFlags(
                    Intent.FLAG_ACTIVITY_NEW_TASK |
                    Intent.FLAG_ACTIVITY_CLEAR_TASK
            );
            startActivity(intent);
            finish();
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_login);

        // ---------------------------------------------
        // Firebase
        // ---------------------------------------------

        mAuth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        // ---------------------------------------------
        // Credential Manager
        // ---------------------------------------------

        credentialManager = CredentialManager.create(this);

        // ---------------------------------------------
        // Find Views
        // ---------------------------------------------

        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);

        btnLogin = findViewById(R.id.btnLogin);
        btnGoogle = findViewById(R.id.btnGoogleLogin);

        txtForgot = findViewById(R.id.txtForgot);
        txtSignup = findViewById(R.id.txtSignup);

        // ---------------------------------------------
        // Email Login
        // ---------------------------------------------

        btnLogin.setOnClickListener(v -> loginWithEmail());

        // ---------------------------------------------
        // Google Login
        // ---------------------------------------------

        btnGoogle.setOnClickListener(v -> loginWithGoogle());

        // ---------------------------------------------
        // Forgot Password
        // ---------------------------------------------

        txtForgot.setOnClickListener(v -> forgotPassword());

        // ---------------------------------------------
        // Signup
        // ---------------------------------------------

        txtSignup.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            LoginActivity.this,
                            SignupActivity.class
                    );

            startActivity(intent);
        });
    }

    // =================================================
    // EMAIL / PASSWORD LOGIN
    // =================================================

    private void loginWithEmail() {

        String email =
                etEmail.getText()
                        .toString()
                        .trim();

        String password =
                etPassword.getText()
                        .toString()
                        .trim();

        // ---------------------------------------------
        // Email validation
        // ---------------------------------------------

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

        // ---------------------------------------------
        // Password validation
        // ---------------------------------------------

        if (TextUtils.isEmpty(password)) {

            etPassword.setError("Enter password");
            etPassword.requestFocus();

            return;
        }

        // ---------------------------------------------
        // Disable button
        // ---------------------------------------------

        btnLogin.setEnabled(false);
        btnLogin.setText("Logging in...");

        // ---------------------------------------------
        // Firebase Email Login
        // ---------------------------------------------

        mAuth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(this, task -> {

                    if (task.isSuccessful()) {

                        FirebaseUser user =
                                mAuth.getCurrentUser();

                        if (user != null) {

                            openMainActivity(
                                    user.getUid()
                            );

                        } else {

                            resetLoginButton();

                            showToast(
                                    "Login successful but user not found"
                            );
                        }

                    } else {

                        resetLoginButton();

                        String message =
                                "Login failed";

                        if (task.getException() != null) {

                            message =
                                    task.getException()
                                            .getMessage();
                        }

                        showToast(message);
                    }
                });
    }

    // =================================================
    // GOOGLE LOGIN
    // =================================================

    private void loginWithGoogle() {

        try {

            // -----------------------------------------
            // Google ID option
            // -----------------------------------------

            GetGoogleIdOption googleIdOption =
                    new GetGoogleIdOption.Builder()

                            // IMPORTANT:
                            // This is the WEB client ID.
                            .setServerClientId(
                                    getString(
                                            R.string.default_web_client_id
                                    )
                            )

                            /*
                             * false allows the account selector
                             * to show Google accounts that have
                             * not previously signed into the app.
                             *
                             * This is important for your
                             * "unknown/new Google user" case.
                             */
                            .setFilterByAuthorizedAccounts(false)

                            .build();

            // -----------------------------------------
            // Credential request
            // -----------------------------------------

            GetCredentialRequest request =
                    new GetCredentialRequest.Builder()

                            .addCredentialOption(
                                    googleIdOption
                            )

                            .build();

            // -----------------------------------------
            // Launch Google account selector
            // -----------------------------------------

            credentialManager.getCredentialAsync(

                    this,

                    request,

                    null,

                    getMainExecutor(),

                    new androidx.credentials.CredentialManagerCallback<
                            GetCredentialResponse,
                            androidx.credentials.exceptions.GetCredentialException>() {

                        @Override
                        public void onResult(
                                GetCredentialResponse result) {

                            runOnUiThread(() ->
                                    handleGoogleCredential(
                                            result.getCredential()
                                    )
                            );
                        }

                        @Override
                        public void onError(
                                androidx.credentials.exceptions.GetCredentialException e) {

                            runOnUiThread(() -> {

                                showToast(
                                        "Google sign-in failed: "
                                                + e.getMessage()
                                );
                            });
                        }
                    }
            );

        } catch (Exception e) {

            showToast(
                    "Google sign-in error: "
                            + e.getMessage()
            );
        }
    }

    // =================================================
    // HANDLE GOOGLE CREDENTIAL
    // =================================================

    private void handleGoogleCredential(
            Credential credential) {

        // ---------------------------------------------
        // Check Google credential
        // ---------------------------------------------

        if (credential instanceof CustomCredential) {

            CustomCredential customCredential =
                    (CustomCredential) credential;

            if (TYPE_GOOGLE_ID_TOKEN_CREDENTIAL.equals(
                    customCredential.getType()
            )) {

                try {

                    // ---------------------------------
                    // Extract Google ID token
                    // ---------------------------------

                    GoogleIdTokenCredential googleCredential =
                            GoogleIdTokenCredential.createFrom(
                                    customCredential.getData()
                            );

                    String idToken =
                            googleCredential.getIdToken();

                    // ---------------------------------
                    // Firebase authentication
                    // ---------------------------------

                    firebaseAuthWithGoogle(idToken);

                } catch (Exception e) {

                    showToast(
                            "Unable to read Google account: "
                                    + e.getMessage()
                    );
                }

            } else {

                showToast(
                        "Unsupported Google credential"
                );
            }

        } else {

            showToast(
                    "Invalid Google credential"
            );
        }
    }

    // =================================================
    // FIREBASE GOOGLE AUTH
    // =================================================

    private void firebaseAuthWithGoogle(
            String idToken) {

        // ---------------------------------------------
        // Create Firebase credential
        // ---------------------------------------------

        AuthCredential credential =
                GoogleAuthProvider.getCredential(
                        idToken,
                        null
                );

        // ---------------------------------------------
        // Sign in Firebase
        // ---------------------------------------------

        mAuth.signInWithCredential(credential)
                .addOnCompleteListener(
                        this,
                        task -> {

                            if (task.isSuccessful()) {

                                FirebaseUser user =
                                        mAuth.getCurrentUser();

                                if (user == null) {

                                    showToast(
                                            "Google login failed"
                                    );

                                    return;
                                }

                                // ---------------------------------
                                // Check whether this is a new user
                                // ---------------------------------

                                if (task.getResult()
                                        != null
                                        && task.getResult()
                                        .getAdditionalUserInfo()
                                        != null
                                        && task.getResult()
                                        .getAdditionalUserInfo()
                                        .isNewUser()) {

                                    // NEW GOOGLE USER
                                    createGoogleUserProfile(user);

                                } else {

                                    // EXISTING GOOGLE USER
                                    checkExistingProfile(user);
                                }

                            } else {

                                String message =
                                        "Google authentication failed";

                                if (task.getException() != null) {

                                    message =
                                            task.getException()
                                                    .getMessage();
                                }

                                showToast(message);
                            }
                        }
                );
    }

    // =================================================
    // CREATE NEW GOOGLE USER PROFILE
    // =================================================

    private void createGoogleUserProfile(
            FirebaseUser user) {

        String uid =
                user.getUid();

        String name =
                user.getDisplayName();

        String email =
                user.getEmail();

        // ---------------------------------------------
        // Fallback name
        // ---------------------------------------------

        if (TextUtils.isEmpty(name)) {

            name = "Farmer";
        }

        // ---------------------------------------------
        // Create farmer document
        // ---------------------------------------------

        Map<String, Object> farmer =
                new HashMap<>();

        farmer.put(
                "uid",
                uid
        );

        farmer.put(
                "name",
                name
        );

        farmer.put(
                "email",
                email != null
                        ? email
                        : ""
        );

        // No phone authentication
        farmer.put(
                "phone",
                ""
        );

        farmer.put(
                "language",
                "English"
        );

        farmer.put(
                "farmCount",
                0
        );

        farmer.put(
                "createdAt",
                System.currentTimeMillis()
        );

        farmer.put(
                "loginProvider",
                "google"
        );

        // ---------------------------------------------
        // Save to Firestore
        // ---------------------------------------------

        db.collection("farmers")
                .document(uid)
                .set(farmer)

                .addOnSuccessListener(unused -> {

                    showToast(
                            "Google account created successfully"
                    );

                    openMainActivity(uid);
                })

                .addOnFailureListener(e -> {

                    showToast(
                            "Profile creation failed: "
                                    + e.getMessage()
                    );
                });
    }

    // =================================================
    // EXISTING USER PROFILE
    // =================================================

    private void checkExistingProfile(
            FirebaseUser user) {

        String uid =
                user.getUid();

        db.collection("farmers")
                .document(uid)
                .get()

                .addOnSuccessListener(documentSnapshot -> {

                    // ---------------------------------
                    // Profile exists
                    // ---------------------------------

                    if (documentSnapshot.exists()) {

                        openMainActivity(uid);

                        return;
                    }

                    // ---------------------------------
                    // Auth account exists but profile
                    // does not exist.
                    //
                    // Create it now.
                    // ---------------------------------

                    createGoogleUserProfile(user);
                })

                .addOnFailureListener(e -> {

                    showToast(
                            "Unable to load profile: "
                                    + e.getMessage()
                    );
                });
    }

    // =================================================
    // FORGOT PASSWORD
    // =================================================

    private void forgotPassword() {

        String email =
                etEmail.getText()
                        .toString()
                        .trim();

        if (TextUtils.isEmpty(email)) {

            etEmail.setError(
                    "Enter your email first"
            );

            etEmail.requestFocus();

            return;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {

            etEmail.setError(
                    "Enter a valid email"
            );

            etEmail.requestFocus();

            return;
        }

        // ---------------------------------------------
        // Send password reset email
        // ---------------------------------------------

        mAuth.sendPasswordResetEmail(email)
                .addOnCompleteListener(task -> {

                    if (task.isSuccessful()) {

                        showToast(
                                "Password reset email sent"
                        );

                    } else {

                        String message =
                                "Unable to send reset email";

                        if (task.getException() != null) {

                            message =
                                    task.getException()
                                            .getMessage();
                        }

                        showToast(message);
                    }
                });
    }

    // =================================================
    // OPEN MAIN ACTIVITY
    // =================================================

    private void openMainActivity(
            String uid) {

        Intent intent =
                new Intent(
                        LoginActivity.this,
                        MainActivity.class
                );

        intent.putExtra(
                "USER_UID",
                uid
        );

        startActivity(intent);

        finish();
    }

    // =================================================
    // RESET LOGIN BUTTON
    // =================================================

    private void resetLoginButton() {

        btnLogin.setEnabled(true);
        btnLogin.setText("Login");
    }

    // =================================================
    // TOAST
    // =================================================

    private void showToast(
            String message) {

        Toast.makeText(
                LoginActivity.this,
                message,
                Toast.LENGTH_LONG
        ).show();
    }

}