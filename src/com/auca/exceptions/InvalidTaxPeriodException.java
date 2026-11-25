package com.auca.exceptions;

public class InvalidTaxPeriodException extends RuntimeException {
    public InvalidTaxPeriodException(String message) {
        super(message);
    }
}
