package com.example.foodiefood.utils;

import android.content.Context;
import android.content.SharedPreferences;

import com.example.foodiefood.models.FoodItem;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class FavoritesManager {
    private static FavoritesManager instance;
    private static final String PREF_NAME = "FoodieFoodFavorites";
    private static final String KEY_FAVS = "favorite_item_ids";

    private final SharedPreferences prefs;
    private Set<String> favoriteIds;

    private FavoritesManager(Context context) {
        prefs = context.getApplicationContext().getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        favoriteIds = new HashSet<>(prefs.getStringSet(KEY_FAVS, new HashSet<>()));
    }

    public static synchronized FavoritesManager getInstance(Context context) {
        if (instance == null) {
            instance = new FavoritesManager(context);
        }
        return instance;
    }

    public boolean isFavorite(FoodItem item) {
        if (item == null || item.getId() == null) return false;
        return favoriteIds.contains(item.getId());
    }

    public boolean isFavorite(String itemId) {
        if (itemId == null) return false;
        return favoriteIds.contains(itemId);
    }

    public void toggleFavorite(FoodItem item) {
        if (item == null || item.getId() == null) return;
        if (favoriteIds.contains(item.getId())) {
            favoriteIds.remove(item.getId());
        } else {
            favoriteIds.add(item.getId());
        }
        prefs.edit().putStringSet(KEY_FAVS, favoriteIds).apply();
    }

    public List<FoodItem> getFavoriteItems() {
        List<FoodItem> favList = new ArrayList<>();
        String[] categories = {"Pizza", "Burger", "Sandwich", "French Fries", "Pasta", "Chinese", "South Indian", "Snacks & Nashta", "Gujarati Food", "Punjabi Food", "Desserts", "Beverages"};
        for (String cat : categories) {
            List<FoodItem> categoryItems = FoodRepository.getFoodItemsByCategory(cat);
            for (FoodItem item : categoryItems) {
                if (favoriteIds.contains(item.getId())) {
                    if (!favList.contains(item)) {
                        favList.add(item);
                    }
                }
            }
        }
        return favList;
    }
}
