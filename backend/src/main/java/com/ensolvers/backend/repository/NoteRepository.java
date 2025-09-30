package com.ensolvers.backend.repository;

import com.ensolvers.backend.model.Note;
import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * JPA Repository for the Note entity.
 *
 * Responsibilities:
 * - Provides database access for CRUD operations on notes.
 * - Extends JpaRepository, so it inherits methods like save, findById, findAll, deleteById, etc.
 * - Allows custom queries by defining methods with derived names.
 *
 * Example usage:
 *   List<Note> activeNotes = noteRepository.findByArchived(false);
 */
@Repository
public interface NoteRepository extends JpaRepository<Note, UUID> {

    /**
     * Retrieves all notes filtered by their archived status.
     * @param archived true for archived notes, false for active notes
     * @return List of notes matching the archived status
     */
    List<Note> findByArchived(boolean archived);

    /**
     * Retrieves all notes associated with a specific category ID.
     * @param categoryId UUID of the category
     * @return List of notes linked to the given category
     */
    List<Note> findByCategories_Id(UUID categoryId);

}
