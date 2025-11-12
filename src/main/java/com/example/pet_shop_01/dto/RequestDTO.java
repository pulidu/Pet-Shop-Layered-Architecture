package com.example.pet_shop_01.dto;

public class RequestDTO {
    private String orderId;
    private String orderDateTime;
    private String deliveryDate;
    private String category;
    private String supplierId;
    private String supplierName;
    private int quantity;

    public RequestDTO(String orderId, String orderDateTime, String deliveryDate, String category,
                      String supplierId, String supplierName, int quantity) {
        this.orderId = orderId;
        this.orderDateTime = orderDateTime;
        this.deliveryDate = deliveryDate;
        this.category = category;
        this.supplierId = supplierId;
        this.supplierName = supplierName;
        this.quantity = quantity;
    }

    public String getOrderId() {
        return orderId;
    }

    public String getOrderDateTime() {
        return orderDateTime;
    }

    public String getDeliveryDate() {
        return deliveryDate;
    }

    public String getCategory() {
        return category;
    }

    public String getSupplierId() {
        return supplierId;
    }

    public String getSupplierName() {
        return supplierName;
    }

    public int getQuantity() {
        return quantity;
    }
}
