package com.ensolvers.backend.service;

import com.ensolvers.backend.dto.CategoryDTO;
import com.ensolvers.backend.exception.CategoryAlreadyExistsException;
import com.ensolvers.backend.exception.CategoryNotFoundException;
import com.ensolvers.backend.model.Category;
import com.ensolvers.backend.repository.CategoryRepository;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    // -------------------- CREATE --------------------
    @Transactional
    public CategoryDTO create(CategoryDTO dto) {
        if (categoryRepository.existsByName(dto.getName())) {
            throw new CategoryAlreadyExistsException("Category with name '" + dto.getName() + "' already exists");
        }
        Category category = new Category();
        category.setName(dto.getName());
        Category saved = categoryRepository.save(category);
        return mapToDTO(saved);
    }


    // -------------------- READ --------------------
    public List<CategoryDTO> getAll() {
        return categoryRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public CategoryDTO getById(UUID id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new CategoryNotFoundException(id));
        return mapToDTO(category);
    }

    // -------------------- UPDATE --------------------
    @Transactional
    public CategoryDTO update(UUID id, CategoryDTO dto) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new CategoryNotFoundException(id));

        category.setName(dto.getName());
        Category updated = categoryRepository.save(category);

        return mapToDTO(updated);
    }

    // -------------------- DELETE --------------------
    @Transactional
    public void delete(UUID id) {
        if (!categoryRepository.existsById(id)) {
            throw new CategoryNotFoundException(id);
        }
        categoryRepository.deleteById(id);
    }

    // -------------------- MAPPER --------------------
    private CategoryDTO mapToDTO(Category category) {
        CategoryDTO dto = new CategoryDTO();
        dto.setId(category.getId());
        dto.setName(category.getName());
        return dto;
    }
}