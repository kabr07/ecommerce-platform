package com.ecommerce.inventory.repo;

import com.ecommerce.inventory.domain.ReservationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ReservationRepository extends JpaRepository<ReservationEntity, Long> {

    Optional<ReservationEntity> findByOrderId(String orderId);

    boolean existsByOrderId(String orderId);
}
