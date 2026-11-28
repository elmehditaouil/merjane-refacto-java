package com.nimbleways.springboilerplate.infrastructure;

import com.nimbleways.springboilerplate.application.ports.ProductNotifications;
import com.nimbleways.springboilerplate.domain.StockDecision.Notification;
import com.nimbleways.springboilerplate.domaine.InventoryProduct;
import com.nimbleways.springboilerplate.services.implementations.NotificationService;
import org.springframework.stereotype.Component;

/** Delegates to the exercise's protected notification integration without changing it. */
@Component
public class NotificationAdapter implements ProductNotifications {
    private final NotificationService notifications;

    public NotificationAdapter(NotificationService notifications) {
        this.notifications = notifications;
    }

    @Override
    public void send(InventoryProduct product, Notification notification) {
        switch (notification) {
            case DELAY -> notifications.sendDelayNotification(product.leadTime(), product.name());
            case OUT_OF_STOCK -> notifications.sendOutOfStockNotification(product.name());
            case EXPIRATION -> notifications.sendExpirationNotification(product.name(), product.expiryDate());
            case NONE -> { }
        }
    }
}
