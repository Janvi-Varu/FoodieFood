package com.example.foodiefood;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

import com.example.foodiefood.models.FoodItem;
import com.example.foodiefood.utils.CartManager;
import com.example.foodiefood.utils.FavoritesManager;
import com.google.android.material.button.MaterialButton;

public class FoodDetailActivity extends AppCompatActivity {

    private ImageView btnBackDetail, ivDetailImage, btnFavDetail;
    private TextView tvDetailName, tvDetailRating, tvDetailPrice, tvDetailDesc, tvQuantity, tvTotalPrice;
    private MaterialButton btnMinus, btnPlus, btnAddToCartDetail;

    private int quantity = 1;
    private double unitPrice = 0.0;
    private FoodItem foodItem;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_food_detail);

        btnBackDetail = findViewById(R.id.btnBackDetail);
        btnFavDetail = findViewById(R.id.btnFavDetail);
        ivDetailImage = findViewById(R.id.ivDetailImage);
        tvDetailName = findViewById(R.id.tvDetailName);
        tvDetailRating = findViewById(R.id.tvDetailRating);
        tvDetailPrice = findViewById(R.id.tvDetailPrice);
        tvDetailDesc = findViewById(R.id.tvDetailDesc);
        tvQuantity = findViewById(R.id.tvQuantity);
        tvTotalPrice = findViewById(R.id.tvTotalPrice);
        btnMinus = findViewById(R.id.btnMinus);
        btnPlus = findViewById(R.id.btnPlus);
        btnAddToCartDetail = findViewById(R.id.btnAddToCartDetail);

        foodItem = (FoodItem) getIntent().getSerializableExtra("FOOD_ITEM");
        if (foodItem != null) {
            tvDetailName.setText(foodItem.getName());
            tvDetailRating.setText(String.format("★ %.1f", foodItem.getRating()));
            unitPrice = foodItem.getPrice();
            tvDetailPrice.setText(String.format("₹%.0f", unitPrice));
            tvDetailDesc.setText(foodItem.getDescription());
            ivDetailImage.setImageResource(foodItem.getImageResId());

            boolean isFav = FavoritesManager.getInstance(this).isFavorite(foodItem);
            btnFavDetail.setAlpha(isFav ? 1.0f : 0.4f);

            btnFavDetail.setOnClickListener(v -> {
                FavoritesManager.getInstance(this).toggleFavorite(foodItem);
                boolean nowFav = FavoritesManager.getInstance(this).isFavorite(foodItem);
                btnFavDetail.setAlpha(nowFav ? 1.0f : 0.4f);
                Toast.makeText(this, nowFav ? "Added to Favorites" : "Removed from Favorites", Toast.LENGTH_SHORT).show();
            });
        }

        updateTotalPrice();

        btnBackDetail.setOnClickListener(v -> finish());

        btnMinus.setOnClickListener(v -> {
            if (quantity > 1) {
                quantity--;
                tvQuantity.setText(String.valueOf(quantity));
                updateTotalPrice();
            }
        });

        btnPlus.setOnClickListener(v -> {
            quantity++;
            tvQuantity.setText(String.valueOf(quantity));
            updateTotalPrice();
        });

        btnAddToCartDetail.setOnClickListener(v -> {
            if (foodItem != null) {
                CartManager.getInstance().addItem(foodItem, quantity);
                Toast.makeText(this, "Added " + quantity + " x " + foodItem.getName() + " to Cart!", Toast.LENGTH_SHORT).show();
                finish();
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (foodItem != null && btnFavDetail != null) {
            boolean isFav = FavoritesManager.getInstance(this).isFavorite(foodItem);
            btnFavDetail.setAlpha(isFav ? 1.0f : 0.4f);
        }
    }

    private void updateTotalPrice() {
        double total = unitPrice * quantity;
        tvTotalPrice.setText(String.format("₹%.0f", total));
    }
}
