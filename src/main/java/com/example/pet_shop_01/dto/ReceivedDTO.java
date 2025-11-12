package com.example.pet_shop_01.dto;

public class ReceivedDTO {
    private String orderId;
    private String customerId;
    private String iteamId;
    private int quantity;
    private double totalPrice;
    private String orderDate;

    public ReceivedDTO(String orderId, String customerId, String iteamId, int quantity, double totalPrice, String orderDate) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.iteamId = iteamId;
        this.quantity = quantity;
        this.totalPrice = totalPrice;
        this.orderDate = orderDate;
    }

    // Getters and setters

    public String getOrderId() {
        return orderId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getIteamId() {
        return iteamId;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public String getOrderDate() {
        return orderDate;
    }
}
