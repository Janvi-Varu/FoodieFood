package com.example.foodiefood;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

import com.example.foodiefood.models.CartItem;
import com.example.foodiefood.utils.CartManager;
import com.google.android.material.button.MaterialButton;

import java.util.List;

public class CartActivity extends AppCompatActivity {

    private ImageView btnBackCart;
    private LinearLayout containerCartList, layoutEmptyCart;
    private TextView tvSubtotal, tvDeliveryCharge, tvGrandTotal;
    private MaterialButton btnProceedCheckout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_cart);

        btnBackCart = findViewById(R.id.btnBackCart);
        containerCartList = findViewById(R.id.containerCartList);
        layoutEmptyCart = findViewById(R.id.layoutEmptyCart);
        tvSubtotal = findViewById(R.id.tvSubtotal);
        tvDeliveryCharge = findViewById(R.id.tvDeliveryCharge);
        tvGrandTotal = findViewById(R.id.tvGrandTotal);
        btnProceedCheckout = findViewById(R.id.btnProceedCheckout);

        btnBackCart.setOnClickListener(v -> finish());

        btnProceedCheckout.setOnClickListener(v -> {
            if (CartManager.getInstance().getCartItems().isEmpty()) {
                Toast.makeText(this, "Your cart is empty!", Toast.LENGTH_SHORT).show();
            } else {
                Intent intent = new Intent(CartActivity.this, CheckoutActivity.class);
                startActivity(intent);
            }
        });

        loadCartData();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadCartData();
    }

    private void loadCartData() {
        containerCartList.removeAllViews();
        List<CartItem> items = CartManager.getInstance().getCartItems();

        if (items.isEmpty()) {
            layoutEmptyCart.setVisibility(View.VISIBLE);
            containerCartList.setVisibility(View.GONE);
        } else {
            layoutEmptyCart.setVisibility(View.GONE);
            containerCartList.setVisibility(View.VISIBLE);

            LayoutInflater inflater = LayoutInflater.from(this);
            for (CartItem cartItem : items) {
                View itemView = inflater.inflate(R.layout.item_cart, containerCartList, false);

                TextView tvCartItemName = itemView.findViewById(R.id.tvCartItemName);
                TextView tvCartItemPrice = itemView.findViewById(R.id.tvCartItemPrice);
                TextView tvCartItemQty = itemView.findViewById(R.id.tvCartItemQty);
                MaterialButton btnCartMinus = itemView.findViewById(R.id.btnCartMinus);
                MaterialButton btnCartPlus = itemView.findViewById(R.id.btnCartPlus);
                ImageView btnRemoveItem = itemView.findViewById(R.id.btnRemoveItem);

                tvCartItemName.setText(cartItem.getFoodItem().getName());
                tvCartItemPrice.setText(String.format("₹%.0f", cartItem.getTotalPrice()));
                tvCartItemQty.setText(String.valueOf(cartItem.getQuantity()));

                btnCartMinus.setOnClickListener(v -> {
                    if (cartItem.getQuantity() > 1) {
                        CartManager.getInstance().updateQuantity(cartItem, cartItem.getQuantity() - 1);
                    } else {
                        CartManager.getInstance().removeItem(cartItem);
                    }
                    loadCartData();
                });

                btnCartPlus.setOnClickListener(v -> {
                    CartManager.getInstance().updateQuantity(cartItem, cartItem.getQuantity() + 1);
                    loadCartData();
                });

                btnRemoveItem.setOnClickListener(v -> {
                    CartManager.getInstance().removeItem(cartItem);
                    Toast.makeText(this, cartItem.getFoodItem().getName() + " removed from cart", Toast.LENGTH_SHORT).show();
                    loadCartData();
                });

                containerCartList.addView(itemView);
            }
        }

        // Update pricing summary
        double subtotal = CartManager.getInstance().getSubtotal();
        double delivery = CartManager.getInstance().getDeliveryCharge();
        double grandTotal = CartManager.getInstance().getGrandTotal();

        tvSubtotal.setText(String.format("₹%.0f", subtotal));
        tvDeliveryCharge.setText(String.format("₹%.0f", delivery));
        tvGrandTotal.setText(String.format("₹%.0f", grandTotal));
    }
}
