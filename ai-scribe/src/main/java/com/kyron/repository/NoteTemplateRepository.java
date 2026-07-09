package com.kyron.repository;


import com.kyron.entity.NoteTemplate;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface NoteTemplateRepository
        extends JpaRepository<NoteTemplate, Long> {
        Optional<NoteTemplate> findByActiveTrue();
        Optional<NoteTemplate> findTopByActiveTrueOrderByIdAsc();
}