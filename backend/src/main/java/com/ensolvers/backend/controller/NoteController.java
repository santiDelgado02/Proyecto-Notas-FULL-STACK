package com.ensolvers.backend.controller;

import com.ensolvers.backend.dto.NoteDTO;
import com.ensolvers.backend.dto.NoteResponseDTO;
import com.ensolvers.backend.service.NoteService;
import java.util.List;
import java.util.UUID;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * REST controller for managing notes using DTOs.
 * 
 * Exposes endpoints to:
 * - Create, update, and delete notes
 * - List active and archived notes
 * - Archive and unarchive notes
 * - Add and remove categories from notes
 *
 * Interacts with NoteService, which handles business logic.
 */
@RestController
@RequestMapping("/api/notes") // Base path for all note-related endpoints
public class NoteController {

    private final NoteService noteService;

    /**
     * Constructor with dependency injection.
     * Spring automatically injects NoteService here.
     */
    public NoteController(NoteService noteService) { 
        this.noteService = noteService; 
    }

    // ------------------- CREATE -------------------

    /**
     * Creates a new note.
     * 
     * @param noteDTO Note data sent in the request body.
     *                Validated automatically thanks to @Valid.
     * @return DTO containing the created note information.
     */
    @PostMapping // POST /api/notes
    public NoteResponseDTO create(@Valid @RequestBody NoteDTO noteDTO) {
        return noteService.create(noteDTO);
    }

    /**
     * Retrieves all notes (both active and archived).
     */
    @GetMapping("/all")
    public List<NoteResponseDTO> getAllNotes() {
        return noteService.getAllNotes();
    }

    @GetMapping("/{id}")
    public ResponseEntity<NoteResponseDTO> getNoteById(@PathVariable UUID id) {
    NoteResponseDTO note = noteService.getNoteById(id);
    return ResponseEntity.ok(note);
    }

    // ------------------- READ -------------------

    /**
     * Retrieves all active notes (not archived).
     */
    @GetMapping("/active") // GET /api/notes/active
    public List<NoteResponseDTO> getActiveNotes() {
        return noteService.getActiveNotes();
    }

    /**
     * Retrieves all archived notes.
     */
    @GetMapping("/archived") // GET /api/notes/archived
    public List<NoteResponseDTO> getArchivedNotes() {
        return noteService.getArchivedNotes();
    }

    // ------------------- UPDATE -------------------

    /**
     * Updates an existing note (only fields sent in the DTO are updated).
     *
     * @param id Unique identifier of the note to update.
     * @param noteDTO New data for the note.
     */
    @PatchMapping("/{id}") // PATCH /api/notes/{id}
    public NoteResponseDTO update(@PathVariable UUID id, @RequestBody NoteDTO noteDTO) {
        return noteService.update(id, noteDTO);
    }

    // ------------------- DELETE -------------------

    /**
     * Deletes a note by its ID.
     */
    @DeleteMapping("/{id}") // DELETE /api/notes/{id}
    public void delete(@PathVariable UUID id) { 
        noteService.delete(id); 
    }

    // ------------------- ARCHIVE / UNARCHIVE -------------------

    /**
     * Archives or unarchives a note.
     *
     * @param id Note ID.
     * @param archive true = archive, false = unarchive.
     */
    @PatchMapping("/{id}/archive") // PATCH /api/notes/{id}/archive?archive=true
    public NoteResponseDTO archive(@PathVariable UUID id, @RequestParam boolean archive) {
        return noteService.archive(id, archive);
    }

    // ------------------- CATEGORY MANAGEMENT -------------------

    /**
     * Adds a category to a note.
     *
     * @param noteId Note ID.
     * @param categoryId Category ID.
     */
    @PostMapping("/{noteId}/categories/{categoryId}") 
    public NoteResponseDTO addCategory(@PathVariable UUID noteId, @PathVariable UUID categoryId) {
        return noteService.addCategory(noteId, categoryId);
    }

    /**
     * Removes a category from a note.
     *
     * @param noteId Note ID.
     * @param categoryId Category ID.
     */
    @DeleteMapping("/{noteId}/categories/{categoryId}")
    public NoteResponseDTO removeCategory(@PathVariable UUID noteId, @PathVariable UUID categoryId) {
        return noteService.removeCategory(noteId, categoryId);
    }

    // -------------------- GET NOTES BY CATEGORY --------------------

    /**
     * Retrieves all notes associated with a given category.
     *
     * @param categoryId UUID of the category to filter notes by
     * @return List of NoteResponseDTO objects that belong to the given category
     */
    @GetMapping("/by-category/{categoryId}")
    public ResponseEntity<List<NoteResponseDTO>> getNotesByCategory(@PathVariable UUID categoryId) {
        return ResponseEntity.ok(noteService.getNotesByCategory(categoryId));
    }
}
