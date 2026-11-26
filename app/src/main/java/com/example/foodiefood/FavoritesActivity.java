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

import com.example.foodiefood.models.FoodItem;
import com.example.foodiefood.utils.CartManager;
import com.example.foodiefood.utils.FavoritesManager;
import com.google.android.material.button.MaterialButton;

import java.util.List;

public class FavoritesActivity extends AppCompatActivity {

    private LinearLayout containerFavorites;
    private TextView tvEmptyFavorites;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_favorites);

        ImageView btnBackFavorites = findViewById(R.id.btnBackFavorites);
        containerFavorites = findViewById(R.id.containerFavorites);
        tvEmptyFavorites = findViewById(R.id.tvEmptyFavorites);

        btnBackFavorites.setOnClickListener(v -> finish());

        loadFavorites();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadFavorites();
    }

    private void loadFavorites() {
        List<FoodItem> favItems = FavoritesManager.getInstance(this).getFavoriteItems();
        containerFavorites.removeAllViews();

        if (favItems == null || favItems.isEmpty()) {
            tvEmptyFavorites.setVisibility(View.VISIBLE);
            return;
        }

        tvEmptyFavorites.setVisibility(View.GONE);
        LayoutInflater inflater = LayoutInflater.from(this);

        for (FoodItem item : favItems) {
            View itemView = inflater.inflate(R.layout.item_food, containerFavorites, false);

            TextView tvFoodName = itemView.findViewById(R.id.tvFoodName);
            TextView tvFoodPrice = itemView.findViewById(R.id.tvFoodPrice);
            MaterialButton btnAddCart = itemView.findViewById(R.id.btnAddCart);
            ImageView btnFavItem = itemView.findViewById(R.id.btnFavItem);

            tvFoodName.setText(item.getName());
            tvFoodPrice.setText(String.format("₹%.0f", item.getPrice()));

            // Set favorite icon state (filled heart since it's in favorites)
            if (btnFavItem != null) {
                btnFavItem.setImageResource(R.drawable.ic_launcher_foreground); // Favorite icon active
                btnFavItem.setOnClickListener(v -> {
                    FavoritesManager.getInstance(this).toggleFavorite(item);
                    Toast.makeText(this, item.getName() + " removed from favorites", Toast.LENGTH_SHORT).show();
                    loadFavorites();
                });
            }

            // Click item to open FoodDetailActivity
            itemView.setOnClickListener(v -> {
                Intent intent = new Intent(FavoritesActivity.this, FoodDetailActivity.class);
                intent.putExtra("FOOD_ITEM", item);
                startActivity(intent);
            });

            // Click Add to Cart
            btnAddCart.setOnClickListener(v -> {
                CartManager.getInstance().addItem(item, 1);
                Toast.makeText(this, item.getName() + " added to cart!", Toast.LENGTH_SHORT).show();
            });

            containerFavorites.addView(itemView);
        }
    }
}
