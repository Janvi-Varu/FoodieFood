package com.example.foodiefood;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.UserProfileChangeRequest;

public class EditProfileActivity extends AppCompatActivity {

    private TextInputEditText etFullName, etEmail, etMobile;
    private TextInputLayout tilFullName, tilMobile;
    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_edit_profile);

        mAuth = FirebaseAuth.getInstance();

        ImageView btnBack = findViewById(R.id.btnBackEditProfile);
        etFullName = findViewById(R.id.etFullName);
        etEmail = findViewById(R.id.etEmail);
        etMobile = findViewById(R.id.etMobile);
        tilFullName = findViewById(R.id.tilFullName);
        tilMobile = findViewById(R.id.tilMobile);
        MaterialButton btnSaveChanges = findViewById(R.id.btnSaveChanges);
        MaterialButton btnCancel = findViewById(R.id.btnCancel);

        btnBack.setOnClickListener(v -> finish());
        btnCancel.setOnClickListener(v -> finish());

        loadCurrentUserData();

        btnSaveChanges.setOnClickListener(v -> saveProfileDetails());
    }

    private void loadCurrentUserData() {
        FirebaseUser currentUser = mAuth.getCurrentUser();
        SharedPreferences prefs = getSharedPreferences("FoodieFoodPrefs", MODE_PRIVATE);
        String savedName = prefs.getString("user_fullname", "");
        String savedPhone = prefs.getString("user_phone", "");

        String name;
        String email;
        String phone;

        if (currentUser != null) {
            String firebaseName = currentUser.getDisplayName();
            if (!TextUtils.isEmpty(savedName)) {
                name = savedName;
            } else if (!TextUtils.isEmpty(firebaseName)) {
                name = firebaseName;
            } else if (currentUser.getEmail() != null) {
                name = currentUser.getEmail().split("@")[0];
            } else {
                name = "Food Lover";
            }
            email = currentUser.getEmail();
            phone = savedPhone;
        } else {
            name = !TextUtils.isEmpty(savedName) ? savedName : "Food Lover";
            email = "guest@foodiefood.com";
            phone = savedPhone;
        }

        etFullName.setText(name);
        etEmail.setText(!TextUtils.isEmpty(email) ? email : "No email available");
        etMobile.setText(phone);
    }

    private void saveProfileDetails() {
        String fullName = etFullName.getText() != null ? etFullName.getText().toString().trim() : "";
        String mobile = etMobile.getText() != null ? etMobile.getText().toString().trim() : "";

        // Reset errors
        tilFullName.setError(null);
        tilMobile.setError(null);

        boolean isValid = true;

        if (TextUtils.isEmpty(fullName)) {
            tilFullName.setError(getString(R.string.error_empty_name));
            etFullName.requestFocus();
            isValid = false;
        }

        // Validate mobile number: must contain exactly 10 digits
        if (TextUtils.isEmpty(mobile) || mobile.length() != 10 || !mobile.matches("\\d{10}")) {
            tilMobile.setError(getString(R.string.error_invalid_mobile));
            if (isValid) {
                etMobile.requestFocus();
            }
            isValid = false;
        }

        if (!isValid) {
            return;
        }

        // Save persistently to SharedPreferences
        SharedPreferences prefs = getSharedPreferences("FoodieFoodPrefs", MODE_PRIVATE);
        prefs.edit()
                .putString("user_fullname", fullName)
                .putString("user_phone", mobile)
                .apply();

        // Update Firebase User Profile display name if logged in
        FirebaseUser currentUser = mAuth.getCurrentUser();
        if (currentUser != null) {
            UserProfileChangeRequest profileUpdates = new UserProfileChangeRequest.Builder()
                    .setDisplayName(fullName)
                    .build();
            currentUser.updateProfile(profileUpdates);
        }

        Toast.makeText(this, R.string.profile_updated_success, Toast.LENGTH_SHORT).show();
        finish();
    }
}
