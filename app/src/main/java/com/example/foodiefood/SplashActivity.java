package com.example.foodiefood;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

import com.google.firebase.auth.FirebaseAuth;

public class SplashActivity extends AppCompatActivity {

    private static final int SPLASH_DELAY = 2800; // 2.8 seconds

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_splash);

        View contentGroup = findViewById(R.id.contentGroup);

        // Initial state for animation
        contentGroup.setAlpha(0f);
        contentGroup.setScaleX(0.8f);
        contentGroup.setScaleY(0.8f);

        // Smooth fade-in and scale-up animation
        contentGroup.animate()
                .alpha(1f)
                .scaleX(1f)
                .scaleY(1f)
                .setDuration(1000)
                .setInterpolator(new android.view.animation.OvershootInterpolator(1.2f))
                .start();

        // Delay and navigate
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            FirebaseAuth mAuth = FirebaseAuth.getInstance();
            Intent intent;
            if (mAuth.getCurrentUser() != null) {
                // User is already logged in, go directly to Home Screen (MainActivity)
                intent = new Intent(SplashActivity.this, MainActivity.class);
            } else {
                // Not logged in, go to WelcomeActivity
                intent = new Intent(SplashActivity.this, WelcomeActivity.class);
            }
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
        }, SPLASH_DELAY);
    }
}
