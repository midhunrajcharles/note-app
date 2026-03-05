package com.example.demo1.controller;

import com.example.demo1.model.Note;
import com.example.demo1.repository.NoteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController                  // This class handles HTTP requests
@RequestMapping("/notes")        // Base URL: /notes
@CrossOrigin(origins = "*")      // Allow frontend (React/HTML) to call this API
public class NoteController {

    @Autowired                   // Spring auto-creates and injects NoteRepository
    private NoteRepository noteRepository;

    // ── CREATE ────────────────────────────────────────────────────────────────
    // POST /notes
    // Body: { "title": "Meeting", "description": "Discuss backend" }
    @PostMapping
    public Note createNote(@RequestBody Note note) {
        return noteRepository.save(note);
        // → INSERT INTO notes (title, description) VALUES (?, ?)
    }

    // ── READ (LL) ────────────────────────────────────────────────────────────
    // 
    @GetMapping
    public List<Note> getAllNotes() {
        return noteRepository.findAll();
        // → SELECT * FROM notes
    }

    // ── READ (ONE) ────────────────────────────────────────────────────────────
    // GET /notes/1
    @GetMapping("/{id}")
    public ResponseEntity<Note> getNoteById(@PathVariable Long id) {
        return noteRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
        // → SELECT * FROM notes WHERE id = ?
    }

    // ── UPDATE ────────────────────────────────────────────────────────────────
    // PUT /notes/1
    // Body: { "title": "Updated Title", "description": "New description" }
    @PutMapping("/{id}")
    public ResponseEntity<Note> updateNote(@PathVariable Long id,
                                           @RequestBody Note updatedNote) {
        return noteRepository.findById(id)
                .map(note -> {
                    note.setTitle(updatedNote.getTitle());
                    note.setDescription(updatedNote.getDescription());
                    return ResponseEntity.ok(noteRepository.save(note));
                    // → UPDATE notes SET title=?, description=? WHERE id=?
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // ── DELETE ────────────────────────────────────────────────────────────────
    // DELETE /notes/1
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteNote(@PathVariable Long id) {
        if (!noteRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        noteRepository.deleteById(id);
        // → DELETE FROM notes WHERE id = ?
        return ResponseEntity.ok("Note deleted successfully");
    }
}
