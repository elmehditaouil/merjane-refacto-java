package com.nimbleways.springboilerplate.domain;

/** The stock and customer communication resulting from processing one product. */
public record StockDecision(int available, Notification notification, boolean saveRequired) {
    /** Customer messages supported by the existing notification integration. */
    public enum Notification {
        NONE, DELAY, OUT_OF_STOCK, EXPIRATION
    }
}
