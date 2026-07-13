package com.kyron.repository;

import com.kyron.entity.Encounter;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;


public interface EncounterRepository
        extends JpaRepository<Encounter, Long> {

    List<Encounter> findByPatientIdAndIdNotOrderByCreatedAtDesc(
            Long patientId,
            Long encounterId
    );

    Optional<Encounter> findByIdAndProviderId(
            Long encounterId,
            Long providerId
    );

    List<Encounter> findByProviderIdOrderByCreatedAtDesc(
            Long providerId
    );

    Optional<Encounter> findFirstByProviderIdAndDraftTrueOrderByLastEditedDesc(Long providerId);

    Optional<Encounter> findTopByProviderIdAndDraftTrueOrderByLastEditedDesc(Long providerId);
}