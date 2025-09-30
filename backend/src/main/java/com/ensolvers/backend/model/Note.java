package com.ensolvers.backend.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

import org.hibernate.annotations.UuidGenerator;

/**
 * Entidad que representa una nota del usuario.
 * Cada nota tiene:
 * - Un identificador único (UUID)
 * - Título obligatorio
 * - Contenido opcional
 * - Estado de archivado
 * - Fechas de creación y actualización
 * - Relación Many-to-Many con categorías
 */
@Entity
@Table(name = "notes")
public class Note {

    // ------------------- Identificador -------------------
    /**
     * UUID único generado automáticamente para cada nota.
     * Reemplaza al Long usado anteriormente.
     */
    @Id
    @GeneratedValue
    @UuidGenerator 
    private UUID id;

    // ------------------- Campos principales -------------------
    /** Título obligatorio de la nota */
    @NotBlank
    private String title;

    /** Contenido opcional de la nota */
    private String content;

    /** Indica si la nota está archivada. Por defecto false */
    private boolean archived = false;

    // ------------------- Timestamps -------------------
    /** Fecha y hora de creación de la nota */
    private LocalDateTime createdAt;

    /** Fecha y hora de la última actualización */
    private LocalDateTime updatedAt;

    // ------------------- Relación con categorías -------------------
    /**
     * Conjunto de categorías asociadas a la nota.
     * Relación Many-to-Many con tabla intermedia 'note_categories'.
     */
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "note_category",
        joinColumns = @JoinColumn(name = "note_id"),
        inverseJoinColumns = @JoinColumn(name = "category_id")
    )
    private Set<Category> categories = new HashSet<>();

    // ------------------- Constructores -------------------
    public Note() {}

    public Note(String title, String content) {
        this.title = title;
        this.content = content;
        this.archived = false;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    // ------------------- Getters y Setters -------------------
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public boolean isArchived() { return archived; }
    public void setArchived(boolean archived) { this.archived = archived; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    public Set<Category> getCategories() { return categories; }
    public void setCategories(Set<Category> categories) { this.categories = categories; }

    // ------------------- equals y hashCode -------------------
    /**
     * Dos notas se consideran iguales si tienen el mismo UUID no nulo.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Note)) return false;
        Note note = (Note) o;
        return id != null && id.equals(note.getId());
    }

    /**
     * HashCode constante para evitar NullPointerException en notas no persistidas.
     */
    @Override
    public int hashCode() {
        return 31;
    }

    // ------------------- Callbacks de JPA -------------------
    /**
     * Se ejecuta antes de persistir la entidad para inicializar timestamps.
     */
    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    /**
     * Se ejecuta antes de actualizar la entidad para actualizar timestamp.
     */
    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}
