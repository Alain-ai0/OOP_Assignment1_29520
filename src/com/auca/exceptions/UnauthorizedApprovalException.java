package com.auca.exceptions;

public class UnauthorizedApprovalException extends RuntimeException {
    public UnauthorizedApprovalException(String message) {
        super(message);
    }
}
