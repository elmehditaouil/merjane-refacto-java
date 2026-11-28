package com.nimbleways.springboilerplate.application;

/** Identifies an invalid order request separately from infrastructure argument errors. */
public class InvalidOrderIdException extends IllegalArgumentException {
    public InvalidOrderIdException() {
        super("Order id must be positive");
    }
}
