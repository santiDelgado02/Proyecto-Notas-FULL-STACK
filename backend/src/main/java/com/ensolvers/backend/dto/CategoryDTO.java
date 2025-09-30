package com.ensolvers.backend.dto;

import java.util.UUID;

import jakarta.validation.constraints.NotBlank;

/**
 * CategoryDTO
 * 
 * DTO (Data Transfer Object) para representar una categoría de forma simplificada.
 * 
 * Propósito:
 * - Usado para enviar información de categorías al frontend o entre capas sin exponer la entidad completa.
 * - Contiene solo los campos necesarios: id y name.
 * 
 * Ventajas:
 * - Evita exponer relaciones complejas o internas de la entidad Category.
 * - Facilita el mantenimiento y futuras modificaciones.
 */
public class CategoryDTO {

    private UUID id;   // Identificador único de la categoría
    
    @NotBlank(message = "Category name must not be empty")
    private String name; // Nombre de la categoría

    // -------------------- GETTERS Y SETTERS --------------------
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}
