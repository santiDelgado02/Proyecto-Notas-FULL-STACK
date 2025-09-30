package com.ensolvers.backend.exception;

import java.util.UUID;

public class CategoryNotFoundException extends RuntimeException {
    public CategoryNotFoundException(UUID id) {
        super("Categoría con ID " + id + " no encontrada");
    }
}