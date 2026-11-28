package com.nimbleways.springboilerplate.application.ports;

import com.nimbleways.springboilerplate.domain.StockDecision.Notification;
import com.nimbleways.springboilerplate.domaine.InventoryProduct;

/** Customer communication requested by inventory rules. */
public interface ProductNotifications {
    /** Delivers the existing delay, out-of-stock, or expiration message. */
    void send(InventoryProduct product, Notification notification);
}
