package com.ensolvers.backend.service;

import com.ensolvers.backend.model.Note;
import com.ensolvers.backend.model.Category;
import com.ensolvers.backend.repository.NoteRepository;
import com.ensolvers.backend.repository.CategoryRepository;
import com.ensolvers.backend.dto.CategoryResponseDTO;
import com.ensolvers.backend.dto.NoteDTO;
import com.ensolvers.backend.dto.NoteResponseDTO;
import com.ensolvers.backend.exception.NoteNotFoundException;
import com.ensolvers.backend.exception.CategoryAlreadyAssignedException;
import com.ensolvers.backend.exception.CategoryNotFoundException;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class NoteService {

    private final NoteRepository noteRepository;
    private final CategoryRepository categoryRepository;

    public NoteService(NoteRepository noteRepository, CategoryRepository categoryRepository) {
        this.noteRepository = noteRepository;
        this.categoryRepository = categoryRepository;
    }

    // -------------------- CREATE --------------------
    @Transactional
    public NoteResponseDTO create(NoteDTO noteDTO) {
        Note note = new Note();
        note.setTitle(noteDTO.getTitle());
        note.setContent(noteDTO.getContent());
        Note saved = noteRepository.save(note);
        return mapToResponseDTO(saved);
    }

    // -------------------- READ --------------------
    public List<NoteResponseDTO> getActiveNotes() {
        return noteRepository.findByArchived(false)
                .stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    public List<NoteResponseDTO> getArchivedNotes() {
        return noteRepository.findByArchived(true)
                .stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    public List<NoteResponseDTO> getAllNotes() {
        return noteRepository.findAll()
                .stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    // -------------------- UPDATE --------------------
    @Transactional
    public NoteResponseDTO update(UUID id, NoteDTO noteDTO) {
        Note updated = noteRepository.findById(id)
                .map(n -> {
                    if (noteDTO.getTitle() != null) n.setTitle(noteDTO.getTitle());
                    if (noteDTO.getContent() != null) n.setContent(noteDTO.getContent());
                    return noteRepository.save(n);
                })
                .orElseThrow(() -> new NoteNotFoundException(id));

        return mapToResponseDTO(updated);
    }

    // -------------------- DELETE --------------------
    @Transactional
    public void delete(UUID id) {
        if (!noteRepository.existsById(id)) {
            throw new NoteNotFoundException(id);
        }
        noteRepository.deleteById(id);
    }

    // -------------------- ARCHIVE / UNARCHIVE --------------------
    @Transactional
    public NoteResponseDTO archive(UUID id, boolean archive) {
        Note note = noteRepository.findById(id)
                .orElseThrow(() -> new NoteNotFoundException(id));
        note.setArchived(archive);
        return mapToResponseDTO(noteRepository.save(note));
    }

    // -------------------- CATEGORY MANAGEMENT --------------------
    @Transactional
    public NoteResponseDTO addCategory(UUID noteId, UUID categoryId) {
        Note note = noteRepository.findById(noteId)
            .orElseThrow(() -> new NoteNotFoundException(noteId));
        Category category = categoryRepository.findById(categoryId)
            .orElseThrow(() -> new CategoryNotFoundException(categoryId));

        if (note.getCategories().contains(category)) {
        throw new CategoryAlreadyAssignedException("Category is already assigned to this note");
        }

        note.getCategories().add(category);
        return mapToResponseDTO(noteRepository.save(note));
    }

    @Transactional
    public NoteResponseDTO removeCategory(UUID noteId, UUID categoryId) {
        Note note = noteRepository.findById(noteId)
                .orElseThrow(() -> new NoteNotFoundException(noteId));
        note.getCategories().removeIf(c -> c.getId().equals(categoryId));
        return mapToResponseDTO(noteRepository.save(note));
    }

    // -------------------- GET NOTE BY ID --------------------
    public NoteResponseDTO getNoteById(UUID id) {
        Note note = noteRepository.findById(id)
                .orElseThrow(() -> new NoteNotFoundException(id));
        return mapToResponseDTO(note);
    }

    // -------------------- FILTER BY CATEGORY --------------------
    public List<NoteResponseDTO> getNotesByCategory(UUID categoryId) {
        List<Note> notes = noteRepository.findByCategories_Id(categoryId);
        return notes.stream().map(this::mapToResponseDTO).collect(Collectors.toList());
    }


    // -------------------- MAPPER --------------------
    private NoteResponseDTO mapToResponseDTO(Note note) {
    NoteResponseDTO dto = new NoteResponseDTO();
    dto.setId(note.getId());
    dto.setTitle(note.getTitle());
    dto.setContent(note.getContent());
    dto.setArchived(note.isArchived());

    if (note.getCategories() != null) {
        dto.setCategories(
            note.getCategories().stream()
                .map(c -> {
                    CategoryResponseDTO catDto = new CategoryResponseDTO();
                    catDto.setId(c.getId());
                    catDto.setName(c.getName());
                    return catDto;
                })
                .collect(Collectors.toSet())
        );
    }

    return dto;
}

}
