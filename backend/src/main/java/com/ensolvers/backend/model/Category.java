package com.ensolvers.backend.model;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

import org.hibernate.annotations.UuidGenerator;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.validation.constraints.NotBlank;

/**
 * Representa una categoría que se puede asignar a múltiples notas.
 * Cada categoría tiene un nombre único y puede estar asociada a varias notas.
 * Utiliza una relación Many-to-Many con la entidad Note.
 */
@Entity
@Table(name = "categories")
public class Category {

    /**
     * Identificador único de la categoría.
     * Se genera automáticamente como UUID.
     */
    @Id
    @GeneratedValue
    @UuidGenerator 
    private UUID id;

    /**
     * Nombre de la categoría.
     * No puede estar vacío.
     */
    @NotBlank
    @Column(unique = true)
    private String name;

    /**
     * Conjunto de notas asociadas a esta categoría.
     * Relación inversa Many-to-Many mapeada por la propiedad 'categories' en Note.
     * Se inicializa como HashSet para evitar NullPointerException.
     */
    @ManyToMany(mappedBy = "categories")
    private Set<Note> notes = new HashSet<>();

    // ------------------- Getters y Setters -------------------

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Set<Note> getNotes() { return notes; }
    public void setNotes(Set<Note> notes) { this.notes = notes; }

    // ------------------- equals y hashCode -------------------

    /**
     * Dos categorías se consideran iguales si tienen el mismo id no nulo.
     * Esto es útil para colecciones como Set y asegura que la entidad se compare por identidad persistida.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Category)) return false;
        Category category = (Category) o;
        return id != null && id.equals(category.getId());
    }

    /**
     * HashCode constante para evitar NullPointerException en entidades no persistidas.
     * La comparación real se hace mediante equals().
     */
    @Override
    public int hashCode() {
        return 31;
    }
}
