
package com.jugaadly.market.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import com.jugaadly.market.entity.ExchangeRequest;

public interface ExchangeRequestRepository
        extends JpaRepository<ExchangeRequest, Long> {

    @Query(
        value = "SELECT * FROM exchange_requests WHERE id = :id FOR UPDATE",
        nativeQuery = true
    )
    Optional<ExchangeRequest> findByIdForUpdate(
            @Param("id") Long id);

    List<ExchangeRequest> findByBuyerIdOrderByCreatedAtDesc(
            Long buyerId);

    List<ExchangeRequest>
        findByListingSupplierIdOrderByCreatedAtDesc(
                Long supplierId);
}
