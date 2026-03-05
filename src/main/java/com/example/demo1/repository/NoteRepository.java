package com.example.demo1.repository;

import com.example.demo1.model.Note;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NoteRepository extends JpaRepository<Note, Long> {
    // JpaRepository<Note, Long> gives you these methods for FREE:
    //
    //  save(note)        →  INSERT or UPDATE
    //  findAll()         →  SELECT * FROM notes
    //  findById(id)      →  SELECT * FROM notes WHERE id = ?
    //  deleteById(id)    →  DELETE FROM notes WHERE id = ?
    //  count()           →  SELECT COUNT(*) FROM notes
    //
    // No SQL needed — Spring generates everything automatically.
}
