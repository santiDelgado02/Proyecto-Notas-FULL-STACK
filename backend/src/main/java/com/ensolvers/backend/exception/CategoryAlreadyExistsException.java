package com.ensolvers.backend.exception;

/**
 * Exception thrown when trying to create a category with a name that already exists.
 */
public class CategoryAlreadyExistsException extends RuntimeException {
    public CategoryAlreadyExistsException(String message) {
        super(message);
    }
}