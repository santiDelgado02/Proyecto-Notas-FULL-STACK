package com.ensolvers.backend.dto;

import jakarta.validation.constraints.NotBlank;

/**
 * NoteDTO
 * 
 * DTO para recibir datos de creación o actualización de notas desde el frontend.
 * 
 * Propósito:
 * - Encapsula los datos de entrada de la API: title y content.
 * - Permite validar campos mediante anotaciones como @NotBlank.
 * 
 * Ventajas:
 * - Separación clara entre la entidad Note y los datos que envía el cliente.
 * - Permite aplicar reglas de validación sin afectar la entidad.
 */
public class NoteDTO {
    @NotBlank(message = "Title is mandatory")  // Validación automática
    private String title;

    @NotBlank(message = "Content must not be empty")
    private String content;

    // -------------------- GETTERS Y SETTERS --------------------
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
}
