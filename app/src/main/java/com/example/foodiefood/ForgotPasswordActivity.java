package com.example.foodiefood;

import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.auth.FirebaseAuth;

public class ForgotPasswordActivity extends AppCompatActivity {

    private TextInputEditText etForgotEmail;
    private MaterialButton btnSendResetLink;
    private ProgressBar progressBar;
    private TextView tvBackToLogin;
    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_forgot_password);

        mAuth = FirebaseAuth.getInstance();

        ImageView btnBackForgot = findViewById(R.id.btnBackForgot);
        etForgotEmail = findViewById(R.id.etForgotEmail);
        btnSendResetLink = findViewById(R.id.btnSendResetLink);
        progressBar = findViewById(R.id.progressBar);
        tvBackToLogin = findViewById(R.id.tvBackToLogin);

        btnBackForgot.setOnClickListener(v -> finish());
        tvBackToLogin.setOnClickListener(v -> finish());

        btnSendResetLink.setOnClickListener(v -> sendPasswordResetEmail());
    }

    private void sendPasswordResetEmail() {
        String email = etForgotEmail.getText() != null ? etForgotEmail.getText().toString().trim() : "";

        if (email.isEmpty()) {
            etForgotEmail.setError("Please enter your email address");
            etForgotEmail.requestFocus();
            return;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etForgotEmail.setError("Please enter a valid email address");
            etForgotEmail.requestFocus();
            return;
        }

        progressBar.setVisibility(View.VISIBLE);
        btnSendResetLink.setEnabled(false);
        etForgotEmail.setEnabled(false);

        mAuth.sendPasswordResetEmail(email)
                .addOnCompleteListener(task -> {
                    progressBar.setVisibility(View.GONE);
                    btnSendResetLink.setEnabled(true);
                    etForgotEmail.setEnabled(true);

                    if (task.isSuccessful()) {
                        Toast.makeText(ForgotPasswordActivity.this,
                                "Password reset link has been sent to your registered email. Please check your inbox and spam folder.",
                                Toast.LENGTH_LONG).show();
                        finish();
                    } else {
                        String errorMsg = task.getException() != null ? task.getException().getMessage() : "Failed to send password reset email";
                        Toast.makeText(ForgotPasswordActivity.this, "Error: " + errorMsg, Toast.LENGTH_LONG).show();
                    }
                });
    }
}
