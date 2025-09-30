package com.ensolvers.backend.exception;

import java.util.UUID;

public class NoteNotFoundException extends RuntimeException {
    public NoteNotFoundException(UUID id) {
        super("Nota con ID " + id + " no encontrada");
    }
}
