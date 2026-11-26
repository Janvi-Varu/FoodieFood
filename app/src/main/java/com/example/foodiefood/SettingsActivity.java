package com.example.foodiefood;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.materialswitch.MaterialSwitch;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.auth.FirebaseAuth;

public class SettingsActivity extends AppCompatActivity {

    private MaterialSwitch switchNotifications;
    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_settings);

        mAuth = FirebaseAuth.getInstance();

        ImageView btnBack = findViewById(R.id.btnBackSettings);
        View cardSettingEditProfile = findViewById(R.id.cardSettingEditProfile);
        View cardSettingAddress = findViewById(R.id.cardSettingAddress);
        View cardSettingOrders = findViewById(R.id.cardSettingOrders);
        switchNotifications = findViewById(R.id.switchNotifications);
        View cardSettingPrivacy = findViewById(R.id.cardSettingPrivacy);
        View cardSettingHelp = findViewById(R.id.cardSettingHelp);
        MaterialButton btnLogout = findViewById(R.id.btnLogoutSettings);

        // Header Back Button
        btnBack.setOnClickListener(v -> finish());

        // 1. Edit Profile
        cardSettingEditProfile.setOnClickListener(v -> {
            Intent intent = new Intent(SettingsActivity.this, EditProfileActivity.class);
            startActivity(intent);
        });

        // 2. Saved Delivery Address
        cardSettingAddress.setOnClickListener(v -> showDeliveryAddressDialog());

        // 3. My Orders
        cardSettingOrders.setOnClickListener(v -> {
            Intent intent = new Intent(SettingsActivity.this, MyOrdersActivity.class);
            startActivity(intent);
        });

        // 4. Notifications Preference
        setupNotificationSwitch();

        // 5. Privacy Policy
        cardSettingPrivacy.setOnClickListener(v -> {
            Intent intent = new Intent(SettingsActivity.this, PrivacyPolicyActivity.class);
            startActivity(intent);
        });

        // 6. Help & Support
        if (cardSettingHelp != null) {
            cardSettingHelp.setOnClickListener(v -> {
                Intent intent = new Intent(SettingsActivity.this, HelpSupportActivity.class);
                startActivity(intent);
            });
        }

        // 6. Logout
        btnLogout.setOnClickListener(v -> showLogoutConfirmationDialog());
    }

    private void setupNotificationSwitch() {
        SharedPreferences prefs = getSharedPreferences("FoodieFoodPrefs", MODE_PRIVATE);
        boolean isEnabled = prefs.getBoolean("notifications_enabled", true);
        switchNotifications.setChecked(isEnabled);

        switchNotifications.setOnCheckedChangeListener((buttonView, isChecked) -> {
            prefs.edit().putBoolean("notifications_enabled", isChecked).apply();
            if (isChecked) {
                Toast.makeText(SettingsActivity.this, R.string.notifications_enabled_msg, Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(SettingsActivity.this, R.string.notifications_disabled_msg, Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void showDeliveryAddressDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(R.string.saved_address_setting);

        final TextInputEditText inputAddress = new TextInputEditText(this);
        inputAddress.setHint("House/flat, street, city, PIN");
        SharedPreferences prefs = getSharedPreferences("FoodieFoodPrefs", MODE_PRIVATE);
        String currentAddress = prefs.getString("saved_delivery_address", "");
        if (!currentAddress.isEmpty()) {
            inputAddress.setText(currentAddress);
        }
        builder.setView(inputAddress);

        builder.setPositiveButton("Save Address", (dialog, which) -> {
            String newAddr = inputAddress.getText() != null ? inputAddress.getText().toString().trim() : "";
            if (!newAddr.isEmpty()) {
                prefs.edit().putString("saved_delivery_address", newAddr).apply();
                Toast.makeText(this, "Delivery address updated!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Address cannot be empty", Toast.LENGTH_SHORT).show();
            }
        });
        builder.setNegativeButton(R.string.cancel, (dialog, which) -> dialog.cancel());
        builder.show();
    }

    private void showLogoutConfirmationDialog() {
        new AlertDialog.Builder(this)
                .setTitle(R.string.logout_confirmation_title)
                .setMessage(R.string.logout_confirmation_message)
                .setPositiveButton(R.string.yes, (dialog, which) -> performLogout())
                .setNegativeButton(R.string.cancel, (dialog, which) -> dialog.dismiss())
                .show();
    }

    private void performLogout() {
        mAuth.signOut();
        Intent intent = new Intent(SettingsActivity.this, LoginActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}
