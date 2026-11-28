package com.nimbleways.springboilerplate.application.ports;

import com.nimbleways.springboilerplate.application.InventoryOrder;
import java.util.Optional;

/** Persistence required by order processing, without exposing JPA entities. */
public interface InventoryRepository {
    /** Loads an order and locks its product stock for the surrounding transaction. */
    Optional<InventoryOrder> findOrder(Long orderId);

    /** Persists a calculated stock level for a previously loaded product. */
    void updateStock(Long productId, int available);
}
