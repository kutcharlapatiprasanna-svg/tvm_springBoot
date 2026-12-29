package com.example.tvmmicreoservices_orderservice.dto;

public class Inventory {
    private Long productId;

    private int quantity;

    public Inventory() {
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
