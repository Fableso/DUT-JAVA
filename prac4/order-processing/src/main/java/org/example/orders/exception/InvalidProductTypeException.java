package org.example.orders.exception;

public class InvalidProductTypeException extends OrderProcessingException {
    public InvalidProductTypeException(String message) {
        super(message);
    }
}

