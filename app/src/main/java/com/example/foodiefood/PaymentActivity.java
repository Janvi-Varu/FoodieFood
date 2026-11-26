package com.example.foodiefood;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.view.WindowCompat;

import com.example.foodiefood.utils.CartManager;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;

public class PaymentActivity extends AppCompatActivity {

    private MaterialCardView cardCod, cardUpi, cardCard, cardNetBanking;
    private TextView tvPaySubtotal, tvPayDelivery, tvPayGrandTotal;
    private String selectedPaymentMethod = "COD";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_payment);

        ImageView btnBackPayment = findViewById(R.id.btnBackPayment);
        tvPaySubtotal = findViewById(R.id.tvPaySubtotal);
        tvPayDelivery = findViewById(R.id.tvPayDelivery);
        tvPayGrandTotal = findViewById(R.id.tvPayGrandTotal);

        cardCod = findViewById(R.id.cardCod);
        cardUpi = findViewById(R.id.cardUpi);
        cardCard = findViewById(R.id.cardCard);
        cardNetBanking = findViewById(R.id.cardNetBanking);
        MaterialButton btnContinuePayment = findViewById(R.id.btnContinuePayment);

        btnBackPayment.setOnClickListener(v -> finish());

        String address = getIntent().getStringExtra("ADDRESS");

        // Load order summary amounts from CartManager or Intent
        double subtotal = CartManager.getInstance().getSubtotal();
        double delivery = CartManager.getInstance().getDeliveryCharge();
        double grandTotal = CartManager.getInstance().getGrandTotal();

        tvPaySubtotal.setText(String.format("₹%.0f", subtotal));
        tvPayDelivery.setText(String.format("₹%.0f", delivery));
        tvPayGrandTotal.setText(String.format("₹%.0f", grandTotal));

        // Setup payment option card selection
        cardCod.setOnClickListener(v -> selectPaymentMethod("COD"));
        cardUpi.setOnClickListener(v -> selectPaymentMethod("UPI"));
        cardCard.setOnClickListener(v -> selectPaymentMethod("Card"));
        cardNetBanking.setOnClickListener(v -> selectPaymentMethod("NetBanking"));

        btnContinuePayment.setOnClickListener(v -> {
            if ("COD".equals(selectedPaymentMethod)) {
                // Cash on Delivery proceeds to Order Success
                Intent intent = new Intent(PaymentActivity.this, OrderSuccessActivity.class);
                intent.putExtra("ADDRESS", address);
                intent.putExtra("PAYMENT_METHOD", "Cash on Delivery (COD)");
                startActivity(intent);
                finish();
            } else {
                // Online payment methods are not available yet
                Toast.makeText(this, R.string.online_payment_soon, Toast.LENGTH_LONG).show();
            }
        });
    }

    private void selectPaymentMethod(String method) {
        selectedPaymentMethod = method;
        int orangeColor = ContextCompat.getColor(this, R.color.dark_orange);
        int transparentColor = ContextCompat.getColor(this, android.R.color.transparent);

        // Reset all cards stroke
        cardCod.setStrokeColor(transparentColor);
        cardCod.setStrokeWidth(1);
        cardUpi.setStrokeColor(transparentColor);
        cardUpi.setStrokeWidth(1);
        cardCard.setStrokeColor(transparentColor);
        cardCard.setStrokeWidth(1);
        cardNetBanking.setStrokeColor(transparentColor);
        cardNetBanking.setStrokeWidth(1);

        // Highlight selected card
        switch (method) {
            case "COD":
                cardCod.setStrokeColor(orangeColor);
                cardCod.setStrokeWidth(2);
                break;
            case "UPI":
                cardUpi.setStrokeColor(orangeColor);
                cardUpi.setStrokeWidth(2);
                break;
            case "Card":
                cardCard.setStrokeColor(orangeColor);
                cardCard.setStrokeWidth(2);
                break;
            case "NetBanking":
                cardNetBanking.setStrokeColor(orangeColor);
                cardNetBanking.setStrokeWidth(2);
                break;
        }
    }
}
