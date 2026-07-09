package com.kyron.service;

import com.kyron.entity.Icd10Code;
import com.kyron.repository.Icd10Repository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class Icd10Service {

    private final Icd10Repository repository;

    public Icd10Service(Icd10Repository repository) {
        this.repository = repository;
    }

    public List<Icd10Code> search(String search) {
        return repository.search(search);
    }
}