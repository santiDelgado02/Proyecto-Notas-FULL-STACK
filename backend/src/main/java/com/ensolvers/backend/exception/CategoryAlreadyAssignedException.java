package com.ensolvers.backend.exception;

public class CategoryAlreadyAssignedException extends RuntimeException {
    public CategoryAlreadyAssignedException(String message) {
        super(message);
    }
}
