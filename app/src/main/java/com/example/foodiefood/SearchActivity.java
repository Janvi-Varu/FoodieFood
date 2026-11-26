package com.example.foodiefood;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

import com.example.foodiefood.models.FoodItem;
import com.example.foodiefood.utils.CartManager;
import com.example.foodiefood.utils.FavoritesManager;
import com.example.foodiefood.utils.FoodRepository;
import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;
import java.util.List;

public class SearchActivity extends AppCompatActivity {

    private EditText etSearchInput;
    private ImageView btnClearSearch;
    private LinearLayout containerSearchResults;
    private TextView tvNoResults;

    private final String[] allCategories = {
            "Pizza", "Burger", "Sandwich", "French Fries", "Pasta",
            "Chinese", "South Indian", "Snacks & Nashta", "Gujarati Food",
            "Punjabi Food", "Desserts", "Beverages"
    };

    private List<FoodItem> allFoodItems;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_search);

        ImageView btnBackSearch = findViewById(R.id.btnBackSearch);
        etSearchInput = findViewById(R.id.etSearchInput);
        btnClearSearch = findViewById(R.id.btnClearSearch);
        containerSearchResults = findViewById(R.id.containerSearchResults);
        tvNoResults = findViewById(R.id.tvNoResults);

        btnBackSearch.setOnClickListener(v -> finish());

        // Gather all food items from all categories
        allFoodItems = new ArrayList<>();
        for (String cat : allCategories) {
            allFoodItems.addAll(FoodRepository.getFoodItemsByCategory(cat));
        }

        etSearchInput.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String query = s != null ? s.toString().trim() : "";
                if (query.isEmpty()) {
                    btnClearSearch.setVisibility(View.GONE);
                    containerSearchResults.removeAllViews();
                    tvNoResults.setVisibility(View.GONE);
                } else {
                    btnClearSearch.setVisibility(View.VISIBLE);
                    performSearch(query);
                }
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        btnClearSearch.setOnClickListener(v -> {
            etSearchInput.setText("");
            btnClearSearch.setVisibility(View.GONE);
            containerSearchResults.removeAllViews();
            tvNoResults.setVisibility(View.GONE);
        });

        // Request focus and open keyboard
        etSearchInput.requestFocus();
    }

    private void performSearch(String query) {
        containerSearchResults.removeAllViews();
        String lowerQuery = query.toLowerCase();

        List<FoodItem> matchedItems = new ArrayList<>();
        for (FoodItem item : allFoodItems) {
            if (item.getName().toLowerCase().contains(lowerQuery)) {
                matchedItems.add(item);
            }
        }

        if (matchedItems.isEmpty()) {
            tvNoResults.setVisibility(View.VISIBLE);
            return;
        }

        tvNoResults.setVisibility(View.GONE);
        LayoutInflater inflater = LayoutInflater.from(this);

        for (FoodItem item : matchedItems) {
            View itemView = inflater.inflate(R.layout.item_food, containerSearchResults, false);

            TextView tvFoodName = itemView.findViewById(R.id.tvFoodName);
            TextView tvFoodPrice = itemView.findViewById(R.id.tvFoodPrice);
            MaterialButton btnAddCart = itemView.findViewById(R.id.btnAddCart);
            ImageView btnFavItem = itemView.findViewById(R.id.btnFavItem);

            tvFoodName.setText(item.getName());
            tvFoodPrice.setText(String.format("₹%.0f", item.getPrice()));

            boolean isFav = FavoritesManager.getInstance(this).isFavorite(item);
            btnFavItem.setAlpha(isFav ? 1.0f : 0.4f);

            btnFavItem.setOnClickListener(v -> {
                FavoritesManager.getInstance(this).toggleFavorite(item);
                boolean nowFav = FavoritesManager.getInstance(this).isFavorite(item);
                btnFavItem.setAlpha(nowFav ? 1.0f : 0.4f);
                Toast.makeText(this, nowFav ? "Added to Favorites" : "Removed from Favorites", Toast.LENGTH_SHORT).show();
            });

            // Click item to open FoodDetailActivity
            itemView.setOnClickListener(v -> {
                Intent intent = new Intent(SearchActivity.this, FoodDetailActivity.class);
                intent.putExtra("FOOD_ITEM", item);
                startActivity(intent);
            });

            // Click Add to Cart
            btnAddCart.setOnClickListener(v -> {
                CartManager.getInstance().addItem(item, 1);
                Toast.makeText(this, item.getName() + " added to cart!", Toast.LENGTH_SHORT).show();
            });

            containerSearchResults.addView(itemView);
        }
    }
}
