package com.ecommerce.inventory.service;

import com.ecommerce.inventory.domain.ReservationEntity;
import com.ecommerce.inventory.repo.ReservationRepository;
import com.ecommerce.inventory.repo.StockRepository;
import com.ecommerce.proto.inventory.v1.ReserveResponse;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class InventoryReserveService {

    private final StockRepository stockRepository;
    private final ReservationRepository reservationRepository;

    public InventoryReserveService(StockRepository stockRepository,
                                   ReservationRepository reservationRepository) {
        this.stockRepository = stockRepository;
        this.reservationRepository = reservationRepository;
    }

    @Transactional
    public ReserveResponse reserve(String orderId, String productId, int qty) {
        if (qty <= 0) {
            return ReserveResponse.newBuilder()
                    .setReserved(false)
                    .setReason("qty must be > 0")
                    .build();
        }

        // 0) идемпотентность: если уже есть резервация под orderId — возвращаем тот же результат
        var existing = reservationRepository.findByOrderId(orderId);
        if (existing.isPresent()) {
            ReservationEntity r = existing.get();
            return ReserveResponse.newBuilder()
                    .setReserved("RESERVED".equals(r.getStatus()))
                    .setReason(r.getReason() != null ? r.getReason() : "Already processed for orderId=" + orderId)
                    .build();
        }

        // 1) атомарно пробуем списать остаток
        int updated = stockRepository.tryDecrease(productId, qty);
        if (updated == 0) {
            int available = stockRepository.findById(productId)
                    .map(s -> s.getAvailable())
                    .orElse(0);

            String reason = "Insufficient stock: productId=%s available=%d requested=%d orderId=%s"
                    .formatted(productId, available, qty, orderId);

            // 2) фиксируем отказ (для идемпотентности)
            reservationRepository.save(ReservationEntity.cancelled(orderId, productId, qty, reason));

            return ReserveResponse.newBuilder()
                    .setReserved(false)
                    .setReason(reason)
                    .build();
        }

        // 3) успех — пишем резервацию
        String reason = "Reserved productId=%s qty=%d for orderId=%s".formatted(productId, qty, orderId);
        reservationRepository.save(ReservationEntity.reserved(orderId, productId, qty, reason));

        return ReserveResponse.newBuilder()
                .setReserved(true)
                .setReason(reason)
                .build();
    }
}
