package com.nimbleways.springboilerplate.contollers;


import com.nimbleways.springboilerplate.application.OrderNotFoundException;
import com.nimbleways.springboilerplate.application.InvalidOrderIdException;
import com.nimbleways.springboilerplate.domain.InvalidProductException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/** Maps expected request and inventory failures to meaningful HTTP responses. */
@RestControllerAdvice
public class OrderExceptionHandler {
    @ExceptionHandler(OrderNotFoundException.class)
    public ResponseEntity<ErrorResponse> missingOrder(OrderNotFoundException exception) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ErrorResponse(exception.getMessage()));
    }

    @ExceptionHandler(InvalidProductException.class)
    public ResponseEntity<ErrorResponse> invalidProduct(InvalidProductException exception) {
        return ResponseEntity.unprocessableEntity().body(new ErrorResponse(exception.getMessage()));
    }

    @ExceptionHandler(InvalidOrderIdException.class)
    public ResponseEntity<ErrorResponse> invalidRequest(InvalidOrderIdException exception) {
        return ResponseEntity.badRequest().body(new ErrorResponse(exception.getMessage()));
    }

    /** A stable, small response for expected business errors. */
    public record ErrorResponse(String message) { }
}
