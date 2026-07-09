package com.kyron.repository;

import com.kyron.entity.NoteVersion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import java.util.List;
import java.util.Optional;

public interface NoteVersionRepository
        extends JpaRepository<NoteVersion, Long> {

    Optional<NoteVersion>
    findTopByEncounterIdOrderByVersionNumberDesc(Long encounterId);

    List<NoteVersion> findByEncounterIdOrderByVersionNumberDesc(Long encounterId);
}