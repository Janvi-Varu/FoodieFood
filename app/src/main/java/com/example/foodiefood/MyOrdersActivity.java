package com.example.foodiefood;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

import com.example.foodiefood.models.CartItem;
import com.example.foodiefood.models.Order;
import com.example.foodiefood.utils.OrderManager;

import java.util.List;

public class MyOrdersActivity extends AppCompatActivity {

    private LinearLayout containerMyOrders;
    private TextView tvEmptyOrders;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_my_orders);

        ImageView btnBackMyOrders = findViewById(R.id.btnBackMyOrders);
        containerMyOrders = findViewById(R.id.containerMyOrders);
        tvEmptyOrders = findViewById(R.id.tvEmptyOrders);

        btnBackMyOrders.setOnClickListener(v -> finish());

        loadOrders();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadOrders();
    }

    private void loadOrders() {
        List<Order> orders = OrderManager.getInstance().getOrders();
        containerMyOrders.removeAllViews();

        if (orders == null || orders.isEmpty()) {
            tvEmptyOrders.setVisibility(View.VISIBLE);
            return;
        }

        tvEmptyOrders.setVisibility(View.GONE);
        LayoutInflater inflater = LayoutInflater.from(this);

        for (Order order : orders) {
            View itemView = inflater.inflate(R.layout.item_order, containerMyOrders, false);

            TextView tvOrderId = itemView.findViewById(R.id.tvItemOrderId);
            TextView tvOrderDate = itemView.findViewById(R.id.tvItemOrderDate);
            TextView tvOrderSummary = itemView.findViewById(R.id.tvItemOrderSummary);
            TextView tvOrderAddress = itemView.findViewById(R.id.tvItemOrderAddress);
            TextView tvOrderPayment = itemView.findViewById(R.id.tvItemOrderPayment);
            TextView tvOrderTotal = itemView.findViewById(R.id.tvItemOrderTotal);

            tvOrderId.setText("Order ID: " + order.getOrderId());
            tvOrderDate.setText(order.getDateTime());
            tvOrderAddress.setText(order.getAddress());
            tvOrderPayment.setText(order.getPaymentMethod());
            tvOrderTotal.setText(String.format("₹%.0f", order.getGrandTotal()));

            // Build items summary string (e.g. "Margherita Pizza x1, Burger x2")
            StringBuilder summaryBuilder = new StringBuilder();
            List<CartItem> items = order.getItems();
            if (items != null) {
                for (int i = 0; i < items.size(); i++) {
                    CartItem item = items.get(i);
                    summaryBuilder.append(item.getFoodItem().getName()).append(" x").append(item.getQuantity());
                    if (i < items.size() - 1) {
                        summaryBuilder.append(", ");
                    }
                }
            }
            tvOrderSummary.setText(summaryBuilder.toString());

            // Click card to open TrackOrderActivity
            itemView.setOnClickListener(v -> {
                Intent intent = new Intent(MyOrdersActivity.this, TrackOrderActivity.class);
                intent.putExtra("ORDER_OBJECT", order);
                startActivity(intent);
            });

            containerMyOrders.addView(itemView);
        }
    }
}
