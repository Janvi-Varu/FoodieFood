package com.example.foodiefood.utils;

import com.example.foodiefood.models.CartItem;
import com.example.foodiefood.models.FoodItem;

import java.util.ArrayList;
import java.util.List;

public class CartManager {
    private static CartManager instance;
    private final List<CartItem> cartItems;

    private CartManager() {
        cartItems = new ArrayList<>();
    }

    public static synchronized CartManager getInstance() {
        if (instance == null) {
            instance = new CartManager();
        }
        return instance;
    }

    public List<CartItem> getCartItems() {
        return cartItems;
    }

    public void addItem(FoodItem foodItem, int quantity) {
        for (CartItem item : cartItems) {
            if (item.getFoodItem().getId().equals(foodItem.getId())) {
                item.setQuantity(item.getQuantity() + quantity);
                return;
            }
        }
        cartItems.add(new CartItem(foodItem, quantity));
    }

    public void removeItem(CartItem cartItem) {
        cartItems.remove(cartItem);
    }

    public void updateQuantity(CartItem cartItem, int quantity) {
        if (quantity <= 0) {
            cartItems.remove(cartItem);
        } else {
            cartItem.setQuantity(quantity);
        }
    }

    public double getSubtotal() {
        double subtotal = 0;
        for (CartItem item : cartItems) {
            subtotal += item.getTotalPrice();
        }
        return subtotal;
    }

    public double getDeliveryCharge() {
        return cartItems.isEmpty() ? 0.0 : 40.0; // Flat ₹40 delivery charge
    }

    public double getGrandTotal() {
        if (cartItems.isEmpty()) return 0.0;
        return getSubtotal() + getDeliveryCharge();
    }

    public void clearCart() {
        cartItems.clear();
    }
}
