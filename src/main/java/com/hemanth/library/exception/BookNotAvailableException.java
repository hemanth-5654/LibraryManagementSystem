package com.hemanth.library.exception;

/**
 * Custom exception thrown when trying to issue a book that is unavailable.
 */
public class BookNotAvailableException extends RuntimeException {
    public BookNotAvailableException(String message) {
        super(message);
    }
}
