package com.example.foodiefood;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class OtpVerificationActivity extends AppCompatActivity {

    private TextInputEditText etOtpCode;
    private String userEmail, serverOtp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_otp_verification);

        ImageView btnBackOtp = findViewById(R.id.btnBackOtp);
        etOtpCode = findViewById(R.id.etOtpCode);
        MaterialButton btnVerifyOtp = findViewById(R.id.btnVerifyOtp);

        userEmail = getIntent().getStringExtra("USER_EMAIL");
        serverOtp = getIntent().getStringExtra("SERVER_OTP");

        btnBackOtp.setOnClickListener(v -> finish());

        btnVerifyOtp.setOnClickListener(v -> {
            String enteredOtp = etOtpCode.getText() != null ? etOtpCode.getText().toString().trim() : "";

            if (enteredOtp.isEmpty() || enteredOtp.length() != 6) {
                etOtpCode.setError("Please enter the complete 6-digit OTP");
                etOtpCode.requestFocus();
                return;
            }

            if (enteredOtp.equals(serverOtp)) {
                Toast.makeText(this, "OTP Verified Successfully!", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(OtpVerificationActivity.this, ResetPasswordActivity.class);
                intent.putExtra("USER_EMAIL", userEmail);
                startActivity(intent);
                finish();
            } else {
                Toast.makeText(this, "Invalid OTP. Please check and try again.", Toast.LENGTH_SHORT).show();
                etOtpCode.setError("Incorrect OTP");
                etOtpCode.requestFocus();
            }
        });
    }
}
