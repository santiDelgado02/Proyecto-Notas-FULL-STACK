package com.ensolvers.backend.repository;

import com.ensolvers.backend.model.Category;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio JPA para la entidad Category.
 *
 * Responsabilidades:
 * - Proporciona acceso a la base de datos para operaciones CRUD sobre categorías.
 * - Extiende JpaRepository, por lo que hereda métodos como save, findById, findAll, deleteById, etc.
 * - Actualmente no tiene métodos personalizados, pero pueden añadirse fácilmente si se necesitan consultas específicas.
 *
 * Ejemplo de uso:
 *   Category category = categoryRepository.findById(1L)
 *       .orElseThrow(() -> new RuntimeException("Category not found"));
 */
@Repository
public interface CategoryRepository extends JpaRepository<Category, UUID> {

    boolean existsByName(String name);
    
}
