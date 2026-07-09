package com.kyron.controller;


import com.kyron.entity.NoteTemplate;
import com.kyron.repository.NoteTemplateRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/provider/templates")
public class ProviderTemplateController {


    private final NoteTemplateRepository noteTemplateRepository;


    public ProviderTemplateController(
            NoteTemplateRepository noteTemplateRepository
    ) {

        this.noteTemplateRepository = noteTemplateRepository;

    }



    @GetMapping
    public List<NoteTemplate> getTemplates(){

        return noteTemplateRepository.findAll();

    }

}