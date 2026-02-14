package com.app.ecommerce.dto;

import java.util.List;

public class OrderRequest {

    private Long userId;
    private List<Item> items;

    public static class Item {
        public Long productId;
        public int quantity;
    }

    // getters & setters
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public List<Item> getItems() { return items; }
    public void setItems(List<Item> items) { this.items = items; }
}
