package com.example.demo1.model;

import jakarta.persistence.*;

@Entity                          // Tells Spring: "This is a database table"
@Table(name = "notes")           // Table name will be "notes"
public class Note {

    @Id                                                        // PRIMARY KEY
    @GeneratedValue(strategy = GenerationType.IDENTITY)        // AUTO_INCREMENT
    private Long id;

    @Column(nullable = false)                                  // NOT NULL
    private String title;

    @Column(nullable = false, columnDefinition = "TEXT")       // TEXT NOT NULL
    private String description;

    // ── Constructors ──────────────────────────────────────────────────────────

    public Note() {}

    public Note(String title, String description) {
        this.title = title;
        this.description = description;
    }

    // ── Getters & Setters ────────────────────────────────────────────────────

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
