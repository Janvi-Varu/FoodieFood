package com.example.foodiefood;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

import com.example.foodiefood.models.Order;
import com.example.foodiefood.utils.OrderManager;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

import java.util.List;

public class ProfileActivity extends AppCompatActivity {

    private TextView tvUserName, tvUserEmail, tvUserPhone;
    private MaterialButton btnLogout;
    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_profile);

        mAuth = FirebaseAuth.getInstance();

        tvUserName = findViewById(R.id.tvUserName);
        tvUserEmail = findViewById(R.id.tvUserEmail);
        tvUserPhone = findViewById(R.id.tvUserPhone);
        btnLogout = findViewById(R.id.btnLogout);

        MaterialCardView cardOrderHistory = findViewById(R.id.cardOrderHistory);
        MaterialCardView cardTrackOrder = findViewById(R.id.cardTrackOrder);
        MaterialCardView cardEditProfile = findViewById(R.id.cardEditProfile);
        MaterialCardView cardDeliveryAddress = findViewById(R.id.cardDeliveryAddress);
        MaterialCardView cardSettings = findViewById(R.id.cardSettings);
        MaterialCardView cardHelp = findViewById(R.id.cardHelp);

        loadUserData();

        // 1. My Orders
        cardOrderHistory.setOnClickListener(v -> {
            Intent intent = new Intent(ProfileActivity.this, MyOrdersActivity.class);
            startActivity(intent);
        });

        // 2. Track Order
        cardTrackOrder.setOnClickListener(v -> {
            List<Order> orders = OrderManager.getInstance().getOrders();
            if (orders != null && !orders.isEmpty()) {
                Intent intent = new Intent(ProfileActivity.this, TrackOrderActivity.class);
                intent.putExtra("ORDER_OBJECT", orders.get(0)); // Track most recent order
                startActivity(intent);
            } else {
                Toast.makeText(this, "No active orders to track. Place an order first!", Toast.LENGTH_SHORT).show();
            }
        });

        // 3. Edit Profile
        cardEditProfile.setOnClickListener(v -> {
            Intent intent = new Intent(ProfileActivity.this, EditProfileActivity.class);
            startActivity(intent);
        });

        // 4. Saved Delivery Address
        cardDeliveryAddress.setOnClickListener(v -> showDeliveryAddressDialog());

        // 5. Settings
        cardSettings.setOnClickListener(v -> {
            Intent intent = new Intent(ProfileActivity.this, SettingsActivity.class);
            startActivity(intent);
        });

        // 6. Help & Support
        cardHelp.setOnClickListener(v -> {
            Intent intent = new Intent(ProfileActivity.this, HelpSupportActivity.class);
            startActivity(intent);
        });

        // 7. Logout
        btnLogout.setOnClickListener(v -> showLogoutConfirmationDialog());
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadUserData();
    }

    private void loadUserData() {
        FirebaseUser currentUser = mAuth.getCurrentUser();
        SharedPreferences prefs = getSharedPreferences("FoodieFoodPrefs", MODE_PRIVATE);
        String savedName = prefs.getString("user_fullname", "");
        String savedPhone = prefs.getString("user_phone", "");

        if (currentUser != null) {
            String name = !savedName.isEmpty() ? savedName : currentUser.getDisplayName();
            if (name == null || name.isEmpty()) {
                if (currentUser.getEmail() != null) {
                    name = currentUser.getEmail().split("@")[0];
                } else {
                    name = "Food Lover";
                }
            }
            tvUserName.setText(name);

            String email = currentUser.getEmail();
            if (email != null && !email.isEmpty()) {
                tvUserEmail.setText(email);
            } else {
                tvUserEmail.setText("No email available");
            }

            if (!savedPhone.isEmpty()) {
                tvUserPhone.setText(savedPhone);
            } else {
                tvUserPhone.setText("Add Mobile Number");
            }
        } else {
            tvUserName.setText(!savedName.isEmpty() ? savedName : "Food Lover");
            tvUserEmail.setText("guest@foodiefood.com");
            tvUserPhone.setText(!savedPhone.isEmpty() ? savedPhone : "+91 9876543210");
        }
    }

    private void showDeliveryAddressDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Saved Delivery Address");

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
        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.cancel());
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
        Intent intent = new Intent(ProfileActivity.this, LoginActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}
