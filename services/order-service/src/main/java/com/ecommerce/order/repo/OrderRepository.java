package com.ecommerce.order.repo;

import com.ecommerce.order.domain.OrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * Репозиторий заказов.
 */
public interface OrderRepository extends JpaRepository<OrderEntity, Long> {
    Optional<OrderEntity> findByOrderId(String orderId);
    boolean existsByOrderId(String orderId);
}
