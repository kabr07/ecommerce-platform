package com.ecommerce.inventory.service;

import com.ecommerce.inventory.domain.ReservationEntity;
import com.ecommerce.inventory.domain.StockEntity;
import com.ecommerce.inventory.repo.ReservationRepository;
import com.ecommerce.inventory.repo.StockRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Сервис резерва остатков.
 * Важно: атомарно списываем остаток и пишем reservation.
 */
@Service
public class InventoryReservationService {

    private final StockRepository stockRepository;
    private final ReservationRepository reservationRepository;

    public InventoryReservationService(StockRepository stockRepository,
                                       ReservationRepository reservationRepository) {
        this.stockRepository = stockRepository;
        this.reservationRepository = reservationRepository;
    }

    @Transactional
    public String reserve(String orderId, String productId, int qty) {
        // 0) идемпотентность по orderId
        if (reservationRepository.existsByOrderId(orderId)) {
            return "Already reserved for orderId=" + orderId;
        }

        // 1) атомарно пытаемся списать остаток (обновление 1 строки)
        int updated = stockRepository.tryDecrease(productId, qty);
        if (updated == 0) {
            int available = stockRepository.findById(productId)
                    .map(StockEntity::getAvailable)
                    .orElse(0);

            String reason = "Insufficient stock: productId=%s available=%d requested=%d orderId=%s"
                    .formatted(productId, available, qty, orderId);

            // фиксируем отказ, чтобы повторный запрос по orderId был идемпотентным
            reservationRepository.save(ReservationEntity.cancelled(orderId, productId, qty, reason));
            return reason;
        }

        // 2) успех — пишем резервацию
        String reason = "Reserved productId=%s qty=%d for orderId=%s".formatted(productId, qty, orderId);
        reservationRepository.save(ReservationEntity.reserved(orderId, productId, qty, reason));
        return reason;
    }
}
