package com.kyron.controller;

import com.kyron.entity.Icd10Code;
import com.kyron.service.Icd10Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/icd10")
public class Icd10Controller {

    private final Icd10Service service;

    public Icd10Controller(Icd10Service service) {
        this.service = service;
    }

    @GetMapping("/search")
    public List<Icd10Code> search(
            @RequestParam String q
    ) {
        return service.search(q);
    }
}