package com.nimbleways.springboilerplate.application;

/** Raised when the requested inventory order does not exist. */
public class OrderNotFoundException extends RuntimeException {
    public OrderNotFoundException(Long orderId) {
        super("Order " + orderId + " was not found");
    }
}
