package com.kyron.repository;

import com.kyron.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.Optional;
import java.util.List;

public interface PatientRepository
        extends JpaRepository<Patient, Long> {


    Optional<Patient> findByFirstNameAndLastNameAndDateOfBirth(
            String firstName,
            String lastName,
            LocalDate dateOfBirth
    );

    List<Patient> findByLastNameContainingIgnoreCase(String lastName);
}