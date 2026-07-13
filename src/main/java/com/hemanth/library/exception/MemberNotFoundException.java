package com.hemanth.library.exception;

/**
 * Custom exception thrown when a member is not found.
 */
public class MemberNotFoundException extends RuntimeException {
    public MemberNotFoundException(String message) {
        super(message);
    }
}
