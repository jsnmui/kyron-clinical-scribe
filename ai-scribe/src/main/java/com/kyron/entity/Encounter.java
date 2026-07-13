package com.kyron.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


@Entity
@Table(name = "encounter")
@Data
public class Encounter {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "patient_id",
            nullable = false
    )
    private Patient patient;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "provider_id",
            nullable = false
    )
    private Provider provider;

    @OneToMany(
            mappedBy = "encounter",
            cascade = CascadeType.ALL
    )
    private List<NoteVersion> versions = new ArrayList<>();

    // Raw transcript entered by provider
    @Column(columnDefinition = "TEXT")
    private String transcript;


    // AI-generated SOAP sections
    @Column(columnDefinition = "TEXT")
    private String subjective;


    @Column(columnDefinition = "TEXT")
    private String objective;


    @Column(columnDefinition = "TEXT")
    private String assessment;


    @Column(columnDefinition = "TEXT")
    private String plan;


    private LocalDateTime createdAt;


    private LocalDateTime updatedAt;

    @Column(nullable = false)
    private boolean draft = true;

    @Column(name = "last_edited")
    private LocalDateTime lastEdited;

    @PrePersist
    public void prePersist(){
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }


    @PreUpdate
    public void preUpdate(){
        updatedAt = LocalDateTime.now();
    }
}