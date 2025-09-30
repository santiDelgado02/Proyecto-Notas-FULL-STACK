package com.ensolvers.backend.controller;

import com.ensolvers.backend.dto.CategoryDTO;
import com.ensolvers.backend.service.CategoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import java.util.UUID;

/**
 * REST controller for managing categories.
 * Provides endpoints for CRUD operations on Category entities.
 */
@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    // -------------------- CREATE --------------------
    /**
     * Creates a new category.
     * @param dto Category data from request body
     * @return ResponseEntity containing the created category and HTTP 200 OK
     */
    @PostMapping
    public ResponseEntity<CategoryDTO> create(@Valid @RequestBody CategoryDTO dto) {
        CategoryDTO created = categoryService.create(dto);
        return ResponseEntity.ok(created);
    }

    // -------------------- READ --------------------
    /**
     * Retrieves all categories.
     * @return ResponseEntity with list of all categories and HTTP 200 OK
     */
    @GetMapping
    public ResponseEntity<List<CategoryDTO>> getAll() {
        return ResponseEntity.ok(categoryService.getAll());
    }

    /**
     * Retrieves a single category by its ID.
     * @param id UUID of the category
     * @return ResponseEntity with the category and HTTP 200 OK
     */
    @GetMapping("/{id}")
    public ResponseEntity<CategoryDTO> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(categoryService.getById(id));
    }

    // -------------------- UPDATE --------------------
    /**
     * Updates an existing category by ID.
     * @param id UUID of the category
     * @param dto Category data from request body
     * @return ResponseEntity with the updated category and HTTP 200 OK
     */
    @PutMapping("/{id}")
    public ResponseEntity<CategoryDTO> update(@PathVariable UUID id, @Valid @RequestBody CategoryDTO dto) {
        return ResponseEntity.ok(categoryService.update(id, dto));
    }

    // -------------------- DELETE --------------------
    /**
     * Deletes a category by ID.
     * @param id UUID of the category
     * @return ResponseEntity with HTTP 204 No Content
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        categoryService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
