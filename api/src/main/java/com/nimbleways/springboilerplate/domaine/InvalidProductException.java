package com.nimbleways.springboilerplate.domaine;

/** Signals inventory data that cannot be processed safely. */
public class InvalidProductException extends RuntimeException {
    public InvalidProductException(String message) {
        super(message);
    }
}
