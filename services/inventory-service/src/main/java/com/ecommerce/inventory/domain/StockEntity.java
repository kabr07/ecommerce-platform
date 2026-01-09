package com.ecommerce.inventory.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "stock", schema = "inventory")
public class StockEntity {

    @Id
    @Column(name = "product_id", nullable = false, length = 64)
    private String productId;

    @Column(name = "available", nullable = false)
    private int available;

    protected StockEntity() {}

    public StockEntity(String productId, int available) {
        this.productId = productId;
        this.available = available;
    }

    public String getProductId() { return productId; }
    public int getAvailable() { return available; }

    public void decrease(int qty) { this.available -= qty; }
}
