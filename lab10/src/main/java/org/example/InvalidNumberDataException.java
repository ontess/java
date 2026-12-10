package org.example;

public class InvalidNumberDataException extends Exception {

    public InvalidNumberDataException(String message) {
        super(message);
    }

    public InvalidNumberDataException(String message, Throwable cause) {
        super(message, cause);
    }
}
