package com.nimbleways.springboilerplate.domaine;

import java.time.LocalDate;
import java.util.Objects;

import com.nimbleways.springboilerplate.domain.ProductType;
import com.nimbleways.springboilerplate.domain.StockDecision;
import static com.nimbleways.springboilerplate.domain.StockDecision.Notification.DELAY;
import static com.nimbleways.springboilerplate.domain.StockDecision.Notification.EXPIRATION;
import static com.nimbleways.springboilerplate.domain.StockDecision.Notification.NONE;
import static com.nimbleways.springboilerplate.domain.StockDecision.Notification.OUT_OF_STOCK;

/**
 * An inventory snapshot independent of persistence. Processing returns a decision without
 * mutating the snapshot; order items represent exactly one unit in the existing application.
 */
public record InventoryProduct(Long id, int leadTime, int available, ProductType type,
                               String name, LocalDate expiryDate, LocalDate seasonStartDate, LocalDate seasonEndDate) {

    /** Rejects incomplete rule inputs and negative stock or replenishment durations. */
    public InventoryProduct {
        if (available < 0 || leadTime < 0) {
            throw new InvalidProductException("Stock and lead time must be non-negative");
        }
        if (type == null) {
            throw new InvalidProductException("Product type is required");
        }
        if (type == ProductType.EXPIRABLE && expiryDate == null) {
            throw new InvalidProductException("An expirable product requires an expiration date");
        }
        if (type == ProductType.SEASONAL && (seasonStartDate == null || seasonEndDate == null)) {
            throw new InvalidProductException("A seasonal product requires both season dates");
        }
    }

    /**
     * Processes one requested unit on the supplied business date. Seasonal stock is deducted
     * strictly between the season dates; expiration day is already unavailable.
     *
     * @param today the single business date used throughout the order
     * @return the required stock update and notification, including legacy no-op cases
     */
    public StockDecision processOne(LocalDate today) {
        Objects.requireNonNull(today, "today");
        return switch (type) {
            case NORMAL -> available > 0 ? deductOne()
                    : new StockDecision(available, leadTime > 0 ? DELAY : NONE, leadTime > 0);
            case SEASONAL -> today.isAfter(seasonStartDate) && today.isBefore(seasonEndDate)
                    && available > 0 ? deductOne() : handleSeasonalShortage(today);
            case EXPIRABLE -> handleExpiration(today);
            case UNSUPPORTED -> new StockDecision(available, NONE, false);
        };
    }

    /**
     * Preserves the seasonal fallback: arrival on season end is allowed; arrival after it
     * clears stock. Before season start, stock is retained but customers are notified.
     */
    public StockDecision handleSeasonalShortage(LocalDate today) {
        if (today.plusDays(leadTime).isAfter(seasonEndDate)) {
            return new StockDecision(0, OUT_OF_STOCK, true);
        }
        if (seasonStartDate.isAfter(today)) {
            return new StockDecision(available, OUT_OF_STOCK, true);
        }
        return new StockDecision(available, DELAY, true);
    }

    /** Zero stock retains the original expiration notification, even before expiry. */
    public StockDecision handleExpiration(LocalDate today) {
        return available > 0 && expiryDate.isAfter(today) ? deductOne()
                : new StockDecision(0, EXPIRATION, true);
    }

    private StockDecision deductOne() {
        return new StockDecision(available - 1, NONE, true);
    }
}
