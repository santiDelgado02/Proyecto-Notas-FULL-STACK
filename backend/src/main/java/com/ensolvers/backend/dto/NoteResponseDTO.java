package com.ensolvers.backend.dto;

import java.util.Set;
import java.util.UUID;

/**
 * DTO de salida para representar notas.
 * 
 * Este objeto se devuelve al frontend y contiene:
 * - ID de la nota (UUID)
 * - Título
 * - Contenido
 * - Estado de archivado
 * - Nombres de las categorías asociadas
 */
public class NoteResponseDTO {
    private UUID id;                // Identificador único de la nota
    private String title;           // Título de la nota
    private String content;         // Contenido de la nota
    private boolean archived;       // Estado de archivado
    private Set<CategoryResponseDTO> categories; // Nombres de categorías asociadas

    // -------------------- GETTERS Y SETTERS --------------------
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public boolean isArchived() { return archived; }
    public void setArchived(boolean archived) { this.archived = archived; }

    public Set<CategoryResponseDTO> getCategories() { return categories; }
    public void setCategories(Set<CategoryResponseDTO> categories) { this.categories = categories; }
}