package com.example.foodiefood;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

import com.example.foodiefood.utils.CartManager;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class CheckoutActivity extends AppCompatActivity {

    private TextInputEditText etFullName, etMobile, etHouse, etStreet, etCity, etState, etPinCode;
    private TextView tvCheckoutSubtotal, tvCheckoutDelivery, tvCheckoutGrandTotal;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_checkout);

        ImageView btnBackCheckout = findViewById(R.id.btnBackCheckout);
        etFullName = findViewById(R.id.etFullName);
        etMobile = findViewById(R.id.etMobile);
        etHouse = findViewById(R.id.etHouse);
        etStreet = findViewById(R.id.etStreet);
        etCity = findViewById(R.id.etCity);
        etState = findViewById(R.id.etState);
        etPinCode = findViewById(R.id.etPinCode);

        tvCheckoutSubtotal = findViewById(R.id.tvCheckoutSubtotal);
        tvCheckoutDelivery = findViewById(R.id.tvCheckoutDelivery);
        tvCheckoutGrandTotal = findViewById(R.id.tvCheckoutGrandTotal);
        MaterialButton btnSaveAddress = findViewById(R.id.btnSaveAddress);
        MaterialButton btnPlaceOrder = findViewById(R.id.btnPlaceOrder);

        btnBackCheckout.setOnClickListener(v -> finish());

        loadOrderSummary();
        loadSavedAddress();

        btnSaveAddress.setOnClickListener(v -> {
            if (validateAddressFields()) {
                saveAddressToPreferences();
                Toast.makeText(this, "Address saved successfully!", Toast.LENGTH_SHORT).show();
            }
        });

        btnPlaceOrder.setOnClickListener(v -> {
            if (validateAddressFields()) {
                saveAddressToPreferences();

                if (CartManager.getInstance().getCartItems().isEmpty()) {
                    Toast.makeText(this, "Your cart is empty!", Toast.LENGTH_SHORT).show();
                    return;
                }

                String house = etHouse.getText() != null ? etHouse.getText().toString().trim() : "";
                String street = etStreet.getText() != null ? etStreet.getText().toString().trim() : "";
                String city = etCity.getText() != null ? etCity.getText().toString().trim() : "";
                String state = etState.getText() != null ? etState.getText().toString().trim() : "";
                String pinCode = etPinCode.getText() != null ? etPinCode.getText().toString().trim() : "";

                Intent intent = new Intent(CheckoutActivity.this, PaymentActivity.class);
                intent.putExtra("FULL_NAME", etFullName.getText() != null ? etFullName.getText().toString().trim() : "");
                intent.putExtra("MOBILE", etMobile.getText() != null ? etMobile.getText().toString().trim() : "");
                intent.putExtra("ADDRESS", house + ", " + street + ", " + city + ", " + state + " - " + pinCode);
                startActivity(intent);
            }
        });
    }

    private void loadOrderSummary() {
        double subtotal = CartManager.getInstance().getSubtotal();
        double delivery = CartManager.getInstance().getDeliveryCharge();
        double grandTotal = CartManager.getInstance().getGrandTotal();

        tvCheckoutSubtotal.setText(String.format("₹%.0f", subtotal));
        tvCheckoutDelivery.setText(String.format("₹%.0f", delivery));
        tvCheckoutGrandTotal.setText(String.format("₹%.0f", grandTotal));
    }

    private void loadSavedAddress() {
        SharedPreferences prefs = getSharedPreferences("FoodieFoodPrefs", MODE_PRIVATE);
        String name = prefs.getString("addr_fullname", "");
        String mobile = prefs.getString("addr_mobile", "");
        String house = prefs.getString("addr_house", "");
        String street = prefs.getString("addr_street", "");
        String city = prefs.getString("addr_city", "");
        String state = prefs.getString("addr_state", "");
        String pinCode = prefs.getString("addr_pincode", "");

        if (!name.isEmpty()) etFullName.setText(name);
        if (!mobile.isEmpty()) etMobile.setText(mobile);
        if (!house.isEmpty()) etHouse.setText(house);
        if (!street.isEmpty()) etStreet.setText(street);
        if (!city.isEmpty()) etCity.setText(city);
        if (!state.isEmpty()) etState.setText(state);
        if (!pinCode.isEmpty()) etPinCode.setText(pinCode);
    }

    private boolean validateAddressFields() {
        String fullName = etFullName.getText() != null ? etFullName.getText().toString().trim() : "";
        String mobile = etMobile.getText() != null ? etMobile.getText().toString().trim() : "";
        String house = etHouse.getText() != null ? etHouse.getText().toString().trim() : "";
        String street = etStreet.getText() != null ? etStreet.getText().toString().trim() : "";
        String city = etCity.getText() != null ? etCity.getText().toString().trim() : "";
        String state = etState.getText() != null ? etState.getText().toString().trim() : "";
        String pinCode = etPinCode.getText() != null ? etPinCode.getText().toString().trim() : "";

        if (fullName.isEmpty()) {
            etFullName.setError("Please enter your full name");
            etFullName.requestFocus();
            return false;
        }

        if (mobile.isEmpty() || mobile.length() != 10) {
            etMobile.setError("Please enter a valid 10-digit mobile number");
            etMobile.requestFocus();
            return false;
        }

        if (house.isEmpty()) {
            etHouse.setError("Please enter house/flat number");
            etHouse.requestFocus();
            return false;
        }

        if (street.isEmpty()) {
            etStreet.setError("Please enter street/area");
            etStreet.requestFocus();
            return false;
        }

        if (city.isEmpty()) {
            etCity.setError("Please enter city");
            etCity.requestFocus();
            return false;
        }

        if (state.isEmpty()) {
            etState.setError("Please enter state");
            etState.requestFocus();
            return false;
        }

        if (pinCode.isEmpty() || pinCode.length() != 6) {
            etPinCode.setError("Please enter a valid 6-digit PIN code");
            etPinCode.requestFocus();
            return false;
        }

        return true;
    }

    private void saveAddressToPreferences() {
        String fullName = etFullName.getText() != null ? etFullName.getText().toString().trim() : "";
        String mobile = etMobile.getText() != null ? etMobile.getText().toString().trim() : "";
        String house = etHouse.getText() != null ? etHouse.getText().toString().trim() : "";
        String street = etStreet.getText() != null ? etStreet.getText().toString().trim() : "";
        String city = etCity.getText() != null ? etCity.getText().toString().trim() : "";
        String state = etState.getText() != null ? etState.getText().toString().trim() : "";
        String pinCode = etPinCode.getText() != null ? etPinCode.getText().toString().trim() : "";

        String formattedSummary = house + ", " + street + ", " + city;

        getSharedPreferences("FoodieFoodPrefs", MODE_PRIVATE)
                .edit()
                .putString("addr_fullname", fullName)
                .putString("addr_mobile", mobile)
                .putString("addr_house", house)
                .putString("addr_street", street)
                .putString("addr_city", city)
                .putString("addr_state", state)
                .putString("addr_pincode", pinCode)
                .putString("saved_delivery_address", formattedSummary)
                .apply();
    }
}
