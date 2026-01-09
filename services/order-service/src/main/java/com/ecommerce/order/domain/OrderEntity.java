package com.ecommerce.order.domain;

import jakarta.persistence.*;
import java.time.OffsetDateTime;

/**
 * Заказ в БД.
 * В MVP: один товар в заказе, минимум полей.
 */
@Entity
@Table(name = "orders", schema = "orders")
public class OrderEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="order_id", nullable = false, unique = true)
    private String orderId;

    @Column(name="product_id", nullable = false)
    private String productId;

    @Column(name="qty", nullable = false)
    private int qty;

    @Column(name="status", nullable = false)
    private String status;

    @Column(name="created_at", nullable = false)
    private OffsetDateTime createdAt = OffsetDateTime.now();

    @Column(name="reason")
    private String reason;




    protected OrderEntity() {}

    public OrderEntity(String orderId, String productId, int qty, String status) {
        this.orderId = orderId;
        this.productId = productId;
        this.qty = qty;
        this.status = status;
    }

    public Long getId() { return id; }
    public String getOrderId() { return orderId; }
    public String getProductId() { return productId; }
    public int getQty() { return qty; }
    public String getStatus() { return status; }
    public OffsetDateTime getCreatedAt() { return createdAt; }
    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }

    public void setStatus(String status) { this.status = status; }
}
