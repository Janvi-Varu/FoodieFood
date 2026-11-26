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
import com.example.foodiefood.utils.FoodRepository;
import com.google.android.material.button.MaterialButton;

import java.util.List;

public class FoodListActivity extends AppCompatActivity {

    private TextView tvCategoryTitle;
    private ImageView btnBack;
    private LinearLayout containerFoodList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_food_list);

        tvCategoryTitle = findViewById(R.id.tvCategoryTitle);
        btnBack = findViewById(R.id.btnBack);
        containerFoodList = findViewById(R.id.containerFoodList);

        String categoryName = getIntent().getStringExtra("CATEGORY_NAME");
        if (categoryName == null || categoryName.isEmpty()) {
            categoryName = "Food Menu";
        }
        tvCategoryTitle.setText(categoryName);

        btnBack.setOnClickListener(v -> finish());

        loadFoodItems(categoryName);
    }

    @Override
    protected void onResume() {
        super.onResume();
        String categoryName = getIntent().getStringExtra("CATEGORY_NAME");
        if (categoryName != null) {
            loadFoodItems(categoryName);
        }
    }

    private void loadFoodItems(String category) {
        List<FoodItem> items = FoodRepository.getFoodItemsByCategory(category);
        containerFoodList.removeAllViews();
        LayoutInflater inflater = LayoutInflater.from(this);

        for (FoodItem item : items) {
            View itemView = inflater.inflate(R.layout.item_food, containerFoodList, false);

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
                Intent intent = new Intent(FoodListActivity.this, FoodDetailActivity.class);
                intent.putExtra("FOOD_ITEM", item);
                startActivity(intent);
            });

            // Click Add to Cart
            btnAddCart.setOnClickListener(v -> {
                CartManager.getInstance().addItem(item, 1);
                Toast.makeText(this, item.getName() + " added to cart!", Toast.LENGTH_SHORT).show();
            });

            containerFoodList.addView(itemView);
        }
    }
}
