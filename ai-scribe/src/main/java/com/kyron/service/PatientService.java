package com.kyron.service;

import com.kyron.entity.Patient;
import com.kyron.repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {

    private final PatientRepository repository;

    public PatientService(PatientRepository repository){
        this.repository = repository;
    }


    public List<Patient> search(String lastName){

        return repository
                .findByLastNameContainingIgnoreCase(lastName);
    }
}