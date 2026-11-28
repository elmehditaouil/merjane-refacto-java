package com.nimbleways.springboilerplate.application;

import com.nimbleways.springboilerplate.application.ports.InventoryRepository;
import com.nimbleways.springboilerplate.application.ports.ProductNotifications;
import com.nimbleways.springboilerplate.domain.StockDecision;
import com.nimbleways.springboilerplate.domaine.InventoryProduct;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Clock;
import java.time.LocalDate;

/** Coordinates stock updates and notifications for the existing order-processing endpoint. */
@Service
public class ProcessOrderService {
    private final InventoryRepository inventory;
    private final ProductNotifications notifications;
    private final Clock clock;

    public ProcessOrderService(InventoryRepository inventory, ProductNotifications notifications, Clock clock) {
        this.inventory = inventory;
        this.notifications = notifications;
        this.clock = clock;
    }

    /**
     * Processes each order item as one unit using a single business date. Stock changes
     * share a transaction; repeated calls retain the original repeated-processing behavior.
     *
     * @param orderId positive identifier of an existing order
     * @return the processed order identifier
     * @throws OrderNotFoundException when the order is absent
     * @throws InvalidOrderIdException when the identifier is null or non-positive
     */
    @Transactional
    public Long processOrder(Long orderId) {
        if (orderId == null || orderId <= 0) {
            throw new InvalidOrderIdException();
        }
        InventoryOrder order = inventory.findOrder(orderId)
                .orElseThrow(() -> new OrderNotFoundException(orderId));
        LocalDate today = LocalDate.now(clock);
        for (InventoryProduct product : order.products()) {
            StockDecision decision = product.processOne(today);
            if (decision.saveRequired()) {
                inventory.updateStock(product.id(), decision.available());
            }
            if (decision.notification() != StockDecision.Notification.NONE) {
                notifications.send(product, decision.notification());
            }
        }
        return order.id();
    }
}
