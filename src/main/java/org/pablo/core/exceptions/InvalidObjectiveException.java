package org.pablo.core.exceptions;

public class InvalidObjectiveException extends RuntimeException {
    public InvalidObjectiveException(String message) {
        super("Invalid Objective Exception: " + message);
    }
}
