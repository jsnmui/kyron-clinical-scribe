package com.kyron.entity;


import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;


@Entity
@Table(name = "note_template")
@Data
public class NoteTemplate {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(nullable = false)
    private String name;


    @Column(columnDefinition = "TEXT", nullable = false)
    private String prompt;


    private boolean active = true;


    private LocalDateTime createdAt;


    @PrePersist
    public void onCreate(){

        createdAt = LocalDateTime.now();

    }

}