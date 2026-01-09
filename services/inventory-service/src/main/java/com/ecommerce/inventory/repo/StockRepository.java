package com.ecommerce.inventory.repo;

import com.ecommerce.inventory.domain.StockEntity;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

public interface StockRepository extends JpaRepository<StockEntity, String> {

    Optional<StockEntity> findById(String productId);

    /**
     * Атомарно уменьшаем остаток, только если available >= qty.
     * Возвращает 1 если списали, 0 если не хватило.
     */
    @Modifying
    @Transactional
    @Query("""
           update StockEntity s
              set s.available = s.available - :qty
            where s.productId = :productId
              and s.available >= :qty
           """)
    int tryDecrease(@Param("productId") String productId, @Param("qty") int qty);
}
