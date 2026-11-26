package com.example.foodiefood;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

import com.example.foodiefood.models.FoodItem;
import com.example.foodiefood.utils.CartManager;
import com.example.foodiefood.utils.FavoritesManager;
import com.example.foodiefood.utils.FoodRepository;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private TextView tvGreeting, tvLocation;
    private MaterialCardView cardProfile, cardDish1, cardDish2, cardDish3, cardDish4, cardDish5, cardDish6;
    private ImageView btnFav1, btnFav2, btnFav3, btnFav4, btnFav5, btnFav6;
    private EditText etSearch;
    private MaterialButton btnOrderNow, btnAddCart1, btnAddCart2, btnAddCart3, btnAddCart4, btnAddCart5, btnAddCart6;
    private LinearLayout navHome, navSearch, navFavorites, navCart, navProfile, layoutLocationContainer;
    private LinearLayout llCategoryPizza, llCategoryBurger, llCategorySandwich, llCategoryFries, llCategoryPasta,
            llCategorySouthIndian, llCategorySnacks, llCategoryChinese, llCategoryGujarati, llCategoryPunjabi, llCategoryDesserts, llCategoryBeverages;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

        tvGreeting = findViewById(R.id.tvGreeting);
        tvLocation = findViewById(R.id.tvLocation);
        layoutLocationContainer = findViewById(R.id.layoutLocationContainer);
        cardProfile = findViewById(R.id.cardProfile);
        etSearch = findViewById(R.id.etSearch);
        btnOrderNow = findViewById(R.id.btnOrderNow);

        btnAddCart1 = findViewById(R.id.btnAddCart1);
        btnAddCart2 = findViewById(R.id.btnAddCart2);
        btnAddCart3 = findViewById(R.id.btnAddCart3);
        btnAddCart4 = findViewById(R.id.btnAddCart4);
        btnAddCart5 = findViewById(R.id.btnAddCart5);
        btnAddCart6 = findViewById(R.id.btnAddCart6);

        btnFav1 = findViewById(R.id.btnFav1);
        btnFav2 = findViewById(R.id.btnFav2);
        btnFav3 = findViewById(R.id.btnFav3);
        btnFav4 = findViewById(R.id.btnFav4);
        btnFav5 = findViewById(R.id.btnFav5);
        btnFav6 = findViewById(R.id.btnFav6);

        cardDish1 = findViewById(R.id.cardDish1);
        cardDish2 = findViewById(R.id.cardDish2);
        cardDish3 = findViewById(R.id.cardDish3);
        cardDish4 = findViewById(R.id.cardDish4);
        cardDish5 = findViewById(R.id.cardDish5);
        cardDish6 = findViewById(R.id.cardDish6);

        llCategoryPizza = findViewById(R.id.llCategoryPizza);
        llCategoryBurger = findViewById(R.id.llCategoryBurger);
        llCategorySandwich = findViewById(R.id.llCategorySandwich);
        llCategoryFries = findViewById(R.id.llCategoryFries);
        llCategoryPasta = findViewById(R.id.llCategoryPasta);
        llCategorySouthIndian = findViewById(R.id.llCategorySouthIndian);
        llCategorySnacks = findViewById(R.id.llCategorySnacks);
        llCategoryChinese = findViewById(R.id.llCategoryChinese);
        llCategoryGujarati = findViewById(R.id.llCategoryGujarati);
        llCategoryPunjabi = findViewById(R.id.llCategoryPunjabi);
        llCategoryDesserts = findViewById(R.id.llCategoryDesserts);
        llCategoryBeverages = findViewById(R.id.llCategoryBeverages);

        navHome = findViewById(R.id.navHome);
        navSearch = findViewById(R.id.navSearch);
        navFavorites = findViewById(R.id.navFavorites);
        navCart = findViewById(R.id.navCart);
        navProfile = findViewById(R.id.navProfile);

        loadUserGreeting();

        // Load delivery address in onCreate
        loadSavedAddress();

        // Profile click / Navigation to ProfileActivity
        cardProfile.setOnClickListener(v -> openProfileScreen());
        navProfile.setOnClickListener(v -> openProfileScreen());

        // Location click listener: Allow viewing or updating delivery address directly from Home Screen
        layoutLocationContainer.setOnClickListener(v -> showUpdateAddressDialog());

        // Search Bar click listener to open SearchActivity
        etSearch.setFocusable(false);
        etSearch.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SearchActivity.class);
            startActivity(intent);
        });

        // Category click listeners
        llCategoryPizza.setOnClickListener(v -> openFoodList("Pizza"));
        llCategoryBurger.setOnClickListener(v -> openFoodList("Burger"));
        llCategorySandwich.setOnClickListener(v -> openFoodList("Sandwich"));
        llCategoryFries.setOnClickListener(v -> openFoodList("French Fries"));
        llCategoryPasta.setOnClickListener(v -> openFoodList("Pasta"));
        llCategorySouthIndian.setOnClickListener(v -> openFoodList("South Indian"));
        llCategorySnacks.setOnClickListener(v -> openFoodList("Snacks & Nashta"));
        llCategoryChinese.setOnClickListener(v -> openFoodList("Chinese"));
        llCategoryGujarati.setOnClickListener(v -> openFoodList("Gujarati Food"));
        llCategoryPunjabi.setOnClickListener(v -> openFoodList("Punjabi Food"));
        llCategoryDesserts.setOnClickListener(v -> openFoodList("Desserts"));
        llCategoryBeverages.setOnClickListener(v -> openFoodList("Beverages"));

        // Popular dish cards click listeners to open FoodDetailActivity
        cardDish1.setOnClickListener(v -> openFoodDetail("Pizza", 0));
        cardDish2.setOnClickListener(v -> openFoodDetail("Burger", 0));
        cardDish3.setOnClickListener(v -> openFoodDetail("Sandwich", 1));
        cardDish4.setOnClickListener(v -> openFoodDetail("South Indian", 0));
        cardDish5.setOnClickListener(v -> openFoodDetail("Pizza", 2));
        cardDish6.setOnClickListener(v -> openFoodDetail("Chinese", 0));

        // Setup favorite buttons for popular dishes
        setupFavoriteButton(btnFav1, "Pizza", 0);
        setupFavoriteButton(btnFav2, "Burger", 0);
        setupFavoriteButton(btnFav3, "Sandwich", 1);
        setupFavoriteButton(btnFav4, "South Indian", 0);
        setupFavoriteButton(btnFav5, "Pizza", 2);
        setupFavoriteButton(btnFav6, "Chinese", 0);

        // Order Now
        btnOrderNow.setOnClickListener(v -> Toast.makeText(this, "Special Discount Applied to Your Order!", Toast.LENGTH_SHORT).show());

        // Add to Cart buttons
        btnAddCart1.setOnClickListener(v -> addPopularItem("Pizza", 0));
        btnAddCart2.setOnClickListener(v -> addPopularItem("Burger", 0));
        btnAddCart3.setOnClickListener(v -> addPopularItem("Sandwich", 1));
        btnAddCart4.setOnClickListener(v -> addPopularItem("South Indian", 0));
        btnAddCart5.setOnClickListener(v -> addPopularItem("Pizza", 2));
        btnAddCart6.setOnClickListener(v -> addPopularItem("Chinese", 0));

        // Bottom Navigation actions
        navHome.setOnClickListener(v -> Toast.makeText(this, "Home Screen", Toast.LENGTH_SHORT).show());
        navSearch.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SearchActivity.class);
            startActivity(intent);
        });
        navFavorites.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, FavoritesActivity.class);
            startActivity(intent);
        });
        navCart.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, CartActivity.class);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadUserGreeting();
        loadSavedAddress();
        // Refresh favorite buttons states
        refreshFavoriteButtonState(btnFav1, "Pizza", 0);
        refreshFavoriteButtonState(btnFav2, "Burger", 0);
        refreshFavoriteButtonState(btnFav3, "Sandwich", 1);
        refreshFavoriteButtonState(btnFav4, "South Indian", 0);
        refreshFavoriteButtonState(btnFav5, "Pizza", 2);
        refreshFavoriteButtonState(btnFav6, "Chinese", 0);
    }

    private void loadUserGreeting() {
        SharedPreferences prefs = getSharedPreferences("FoodieFoodPrefs", MODE_PRIVATE);
        String savedName = prefs.getString("user_fullname", "");
        FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();

        if (!savedName.isEmpty()) {
            tvGreeting.setText("Hello, " + savedName + "!");
        } else if (currentUser != null && currentUser.getDisplayName() != null && !currentUser.getDisplayName().isEmpty()) {
            tvGreeting.setText("Hello, " + currentUser.getDisplayName() + "!");
        } else if (currentUser != null && currentUser.getEmail() != null) {
            String emailPrefix = currentUser.getEmail().split("@")[0];
            tvGreeting.setText("Hello, " + emailPrefix + "!");
        } else {
            tvGreeting.setText("Hello, Food Lover!");
        }
    }

    private void setupFavoriteButton(ImageView btnFav, String category, int index) {
        List<FoodItem> items = FoodRepository.getFoodItemsByCategory(category);
        if (items != null && !items.isEmpty()) {
            FoodItem item = items.get(Math.min(index, items.size() - 1));
            boolean isFav = FavoritesManager.getInstance(this).isFavorite(item);
            btnFav.setAlpha(isFav ? 1.0f : 0.4f);

            btnFav.setOnClickListener(v -> {
                FavoritesManager.getInstance(this).toggleFavorite(item);
                boolean nowFav = FavoritesManager.getInstance(this).isFavorite(item);
                btnFav.setAlpha(nowFav ? 1.0f : 0.4f);
                Toast.makeText(this, nowFav ? "Added to Favorites" : "Removed from Favorites", Toast.LENGTH_SHORT).show();
            });
        }
    }

    private void refreshFavoriteButtonState(ImageView btnFav, String category, int index) {
        List<FoodItem> items = FoodRepository.getFoodItemsByCategory(category);
        if (items != null && !items.isEmpty()) {
            FoodItem item = items.get(Math.min(index, items.size() - 1));
            boolean isFav = FavoritesManager.getInstance(this).isFavorite(item);
            if (btnFav != null) {
                btnFav.setAlpha(isFav ? 1.0f : 0.4f);
            }
        }
    }

    private void loadSavedAddress() {
        if (tvLocation != null) {
            String savedAddress = getSharedPreferences("FoodieFoodPrefs", MODE_PRIVATE)
                    .getString("saved_delivery_address", "");
            if (savedAddress != null && !savedAddress.isEmpty()) {
                tvLocation.setText(savedAddress);
            } else {
                tvLocation.setText(R.string.add_delivery_address);
            }
        }
    }

    private void showUpdateAddressDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Delivery Address");

        final TextInputEditText input = new TextInputEditText(this);
        input.setHint("Enter house/flat, street, city");
        String currentAddress = getSharedPreferences("FoodieFoodPrefs", MODE_PRIVATE)
                .getString("saved_delivery_address", "");
        if (currentAddress != null && !currentAddress.isEmpty()) {
            input.setText(currentAddress);
        }
        builder.setView(input);

        builder.setPositiveButton("Save", (dialog, which) -> {
            String newAddress = input.getText() != null ? input.getText().toString().trim() : "";
            if (!newAddress.isEmpty()) {
                getSharedPreferences("FoodieFoodPrefs", MODE_PRIVATE)
                        .edit()
                        .putString("saved_delivery_address", newAddress)
                        .apply();
                tvLocation.setText(newAddress);
                Toast.makeText(this, "Delivery address updated!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Address cannot be empty", Toast.LENGTH_SHORT).show();
            }
        });
        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.cancel());
        builder.show();
    }

    private void addPopularItem(String category, int index) {
        List<FoodItem> items = FoodRepository.getFoodItemsByCategory(category);
        if (items != null && !items.isEmpty()) {
            FoodItem item = items.get(Math.min(index, items.size() - 1));
            CartManager.getInstance().addItem(item, 1);
            Toast.makeText(this, item.getName() + " added to cart!", Toast.LENGTH_SHORT).show();
        }
    }

    private void openFoodList(String categoryName) {
        Intent intent = new Intent(MainActivity.this, FoodListActivity.class);
        intent.putExtra("CATEGORY_NAME", categoryName);
        startActivity(intent);
    }

    private void openFoodDetail(String category, int index) {
        List<FoodItem> items = FoodRepository.getFoodItemsByCategory(category);
        if (items != null && !items.isEmpty()) {
            FoodItem item = items.get(Math.min(index, items.size() - 1));
            Intent intent = new Intent(MainActivity.this, FoodDetailActivity.class);
            intent.putExtra("FOOD_ITEM", item);
            startActivity(intent);
        }
    }

    private void openProfileScreen() {
        Intent intent = new Intent(MainActivity.this, ProfileActivity.class);
        startActivity(intent);
    }
}
