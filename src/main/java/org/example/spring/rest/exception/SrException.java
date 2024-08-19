package org.example.spring.rest.exception;

import java.io.Serial;

public class SrException extends RuntimeException {
    @Serial
    private static final long serialVersionUID = 1L;

    public SrException(String message) {
        super(message);
    }

    public SrException(String message, Throwable cause) {
        super(message, cause);
    }

    public static class NoSuchEmployeeException extends SrException {

        public NoSuchEmployeeException(String message) {
            super(message);
        }

        public NoSuchEmployeeException(String message, Throwable cause) {
            super(message, cause);
        }
    }

    public record IncorrectData(String errorMessage) {
    }

}
