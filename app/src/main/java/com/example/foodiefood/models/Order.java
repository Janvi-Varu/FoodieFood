package com.example.foodiefood.models;

import java.io.Serializable;
import java.util.List;

public class Order implements Serializable {
    private String orderId;
    private String dateTime;
    private String address;
    private List<CartItem> items;
    private double subtotal;
    private double deliveryCharge;
    private double grandTotal;
    private String paymentMethod;

    public Order(String orderId, String dateTime, String address, List<CartItem> items, double subtotal, double deliveryCharge, double grandTotal, String paymentMethod) {
        this.orderId = orderId;
        this.dateTime = dateTime;
        this.address = address;
        this.items = items;
        this.subtotal = subtotal;
        this.deliveryCharge = deliveryCharge;
        this.grandTotal = grandTotal;
        this.paymentMethod = paymentMethod;
    }

    public String getOrderId() { return orderId; }
    public String getDateTime() { return dateTime; }
    public String getAddress() { return address; }
    public List<CartItem> getItems() { return items; }
    public double getSubtotal() { return subtotal; }
    public double getDeliveryCharge() { return deliveryCharge; }
    public double getGrandTotal() { return grandTotal; }
    public String getPaymentMethod() { return paymentMethod; }
}
