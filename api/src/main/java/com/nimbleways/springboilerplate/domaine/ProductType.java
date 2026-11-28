package com.nimbleways.springboilerplate.domain;

/** Supported inventory rules; unsupported stored values retain the legacy no-op behavior. */
public enum ProductType {
    NORMAL, SEASONAL, EXPIRABLE, UNSUPPORTED;

    /** Matches the existing case-sensitive database values. */
    public static ProductType fromStoredValue(String value) {
        if (value == null) {
            throw new com.nimbleways.springboilerplate.domain.InvalidProductException("Product type is required");
        }
        return switch (value) {
            case "NORMAL" -> NORMAL;
            case "SEASONAL" -> SEASONAL;
            case "EXPIRABLE" -> EXPIRABLE;
            default -> UNSUPPORTED;
        };
    }
}
