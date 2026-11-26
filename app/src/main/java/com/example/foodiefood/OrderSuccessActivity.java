package com.example.foodiefood;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

import com.example.foodiefood.models.CartItem;
import com.example.foodiefood.models.Order;
import com.example.foodiefood.utils.CartManager;
import com.example.foodiefood.utils.OrderManager;
import com.google.android.material.button.MaterialButton;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Random;

public class OrderSuccessActivity extends AppCompatActivity {

    private TextView tvOrderId, tvOrderDate, tvOrderAddress, tvOrderPaymentMethod, tvOrderSubtotal, tvOrderDelivery, tvOrderGrandTotal;
    private LinearLayout containerOrderedItems;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_order_success);

        tvOrderId = findViewById(R.id.tvOrderId);
        tvOrderDate = findViewById(R.id.tvOrderDate);
        tvOrderAddress = findViewById(R.id.tvOrderAddress);
        tvOrderPaymentMethod = findViewById(R.id.tvOrderPaymentMethod);
        tvOrderSubtotal = findViewById(R.id.tvOrderSubtotal);
        tvOrderDelivery = findViewById(R.id.tvOrderDelivery);
        tvOrderGrandTotal = findViewById(R.id.tvOrderGrandTotal);
        containerOrderedItems = findViewById(R.id.containerOrderedItems);

        MaterialButton btnTrackOrder = findViewById(R.id.btnTrackOrder);
        MaterialButton btnBackToHome = findViewById(R.id.btnBackToHome);

        // Get address and payment method from Intent (default to COD if not provided)
        String address = getIntent().getStringExtra("ADDRESS");
        if (address == null || address.isEmpty()) {
            address = "123 Food Street, Gourmet City - 380015";
        }

        String paymentMethod = getIntent().getStringExtra("PAYMENT_METHOD");
        if (paymentMethod == null || paymentMethod.isEmpty()) {
            paymentMethod = "Cash on Delivery (COD)";
        }

        // Generate Order ID and Date/Time
        String orderId = "#FF" + (100000 + new Random().nextInt(900000));
        String dateTime = new SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault()).format(new Date());

        tvOrderId.setText("Order ID: " + orderId);
        tvOrderDate.setText(dateTime);
        tvOrderAddress.setText(address);
        tvOrderPaymentMethod.setText(paymentMethod);

        // Get actual cart items and totals
        List<CartItem> cartItems = new ArrayList<>(CartManager.getInstance().getCartItems());
        double subtotal = CartManager.getInstance().getSubtotal();
        double delivery = CartManager.getInstance().getDeliveryCharge();
        double grandTotal = CartManager.getInstance().getGrandTotal();

        tvOrderSubtotal.setText(String.format("₹%.0f", subtotal));
        tvOrderDelivery.setText(String.format("₹%.0f", delivery));
        tvOrderGrandTotal.setText(String.format("₹%.0f", grandTotal));

        // Populate ordered items
        LayoutInflater inflater = LayoutInflater.from(this);
        for (CartItem cartItem : cartItems) {
            View itemView = inflater.inflate(R.layout.item_cart, containerOrderedItems, false);

            // Hide quantity controls and remove button on order confirmation summary card for clean view
            itemView.findViewById(R.id.btnCartMinus).setVisibility(View.GONE);
            itemView.findViewById(R.id.btnCartPlus).setVisibility(View.GONE);
            itemView.findViewById(R.id.btnRemoveItem).setVisibility(View.GONE);

            TextView tvName = itemView.findViewById(R.id.tvCartItemName);
            TextView tvPrice = itemView.findViewById(R.id.tvCartItemPrice);
            TextView tvQty = itemView.findViewById(R.id.tvCartItemQty);

            tvName.setText(cartItem.getFoodItem().getName());
            tvPrice.setText(String.format("₹%.0f", cartItem.getTotalPrice()));
            tvQty.setText("Qty: " + cartItem.getQuantity());

            containerOrderedItems.addView(itemView);
        }

        // Save order to OrderManager for My Orders screen
        Order order = new Order(orderId, dateTime, address, cartItems, subtotal, delivery, grandTotal, paymentMethod);
        OrderManager.getInstance().saveOrder(order);

        // Clear cart ONLY after successful order saving
        CartManager.getInstance().clearCart();

        btnTrackOrder.setOnClickListener(v -> {
            Intent intent = new Intent(OrderSuccessActivity.this, TrackOrderActivity.class);
            intent.putExtra("ORDER_OBJECT", order);
            startActivity(intent);
        });

        btnBackToHome.setOnClickListener(v -> {
            Intent intent = new Intent(OrderSuccessActivity.this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });
    }
}
