package com.arindam.aifarmerassistant;

import com.arindam.aifarmerassistant.BaseActivity;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;


import com.arindam.aifarmerassistant.auth.LoginActivity;
import com.google.firebase.auth.FirebaseAuth;

public class SplashActivity extends BaseActivity {

    private static final int SPLASH_DELAY = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_splash);

        new Handler(Looper.getMainLooper()).postDelayed(() -> {

            FirebaseAuth auth = FirebaseAuth.getInstance();

            if (auth.getCurrentUser() != null) {

                // Existing logged-in user
                Intent intent = new Intent(
                        SplashActivity.this,
                        MainActivity.class
                );

                startActivity(intent);

            } else {

                // New / logged-out user
                Intent intent = new Intent(
                        SplashActivity.this,
                        LoginActivity.class
                );

                startActivity(intent);
            }

            finish();

        }, SPLASH_DELAY);
    }
}