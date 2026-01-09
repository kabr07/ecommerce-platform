package com.ecommerce.inventory.domain;

import jakarta.persistence.*;
import java.time.OffsetDateTime;

/**
 * Резервация товара в inventory.
 * Идемпотентность: order_id уникальный.
 */
@Entity
@Table(name = "reservations", schema = "inventory")
public class ReservationEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "order_id", nullable = false, unique = true, length = 64)
    private String orderId;

    @Column(name = "product_id", nullable = false, length = 64)
    private String productId;

    @Column(name = "qty", nullable = false)
    private int qty;

    @Column(name = "status", nullable = false, length = 32)
    private String status; // RESERVED / CANCELLED

    @Column(name = "reason")
    private String reason;

    @Column(name = "created_at", nullable = false)
    private OffsetDateTime createdAt = OffsetDateTime.now();

    protected ReservationEntity() {
    }

    private ReservationEntity(String orderId, String productId, int qty, String status, String reason) {
        this.orderId = orderId;
        this.productId = productId;
        this.qty = qty;
        this.status = status;
        this.reason = reason;
    }

    // Фабрики — чтобы твой InventoryGrpcService компилился как на скрине
    public static ReservationEntity reserved(String orderId, String productId, int qty, String reason) {
        return new ReservationEntity(orderId, productId, qty, "RESERVED", reason);
    }

    public static ReservationEntity cancelled(String orderId, String productId, int qty, String reason) {
        return new ReservationEntity(orderId, productId, qty, "CANCELLED", reason);
    }

    public Long getId() { return id; }
    public String getOrderId() { return orderId; }
    public String getProductId() { return productId; }
    public int getQty() { return qty; }
    public String getStatus() { return status; }
    public String getReason() { return reason; }
    public OffsetDateTime getCreatedAt() { return createdAt; }
}
