package org.pablo.core.exceptions;

public class InvalidSaveException extends RuntimeException {
    public InvalidSaveException(String message) {
        super("Amount must be greater than 0");
    }
}
