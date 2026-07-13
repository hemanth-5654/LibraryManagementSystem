package com.hemanth.library.exception;

/**
 * Custom exception thrown when a book is not found in the library.
 * Demonstrates: Custom exception creation.
 */
public class BookNotFoundException extends RuntimeException {
    public BookNotFoundException(String message) {
        super(message);
    }
}
