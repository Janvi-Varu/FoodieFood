package com.example.foodiefood.utils;

import com.example.foodiefood.models.Order;

import java.util.ArrayList;
import java.util.List;

public class OrderManager {
    private static OrderManager instance;
    private final List<Order> orders;

    private OrderManager() {
        orders = new ArrayList<>();
    }

    public static synchronized OrderManager getInstance() {
        if (instance == null) {
            instance = new OrderManager();
        }
        return instance;
    }

    public void saveOrder(Order order) {
        orders.add(0, order); // Add to beginning for most recent first
    }

    public List<Order> getOrders() {
        return orders;
    }
}
