package com.example.foodiefood;

import android.os.Bundle;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

public class PrivacyPolicyActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_privacy_policy);

        ImageView btnBack = findViewById(R.id.btnBackPrivacy);
        btnBack.setOnClickListener(v -> finish());
    }
}
