package com.kyron.service;


import com.kyron.dto.NoteTemplateRequest;
import com.kyron.dto.NoteTemplateResponse;
import com.kyron.entity.NoteTemplate;
import com.kyron.repository.NoteTemplateRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class TemplateService {


    private final NoteTemplateRepository repository;


    public TemplateService(NoteTemplateRepository repository) {

        this.repository = repository;

    }



    public NoteTemplateResponse createTemplate(
            NoteTemplateRequest request
    ) {


        NoteTemplate template = new NoteTemplate();


        template.setName(
                request.getName()
        );


        template.setPrompt(
                request.getPrompt()
        );


        template.setActive(true);



        NoteTemplate saved =
                repository.save(template);



        return mapToResponse(saved);

    }





    public List<NoteTemplateResponse> getTemplates(){

        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();

    }





    public NoteTemplateResponse updateTemplate(
            Long id,
            NoteTemplateRequest request
    ){

        NoteTemplate template =
                repository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Template not found"
                                )
                        );


        template.setName(
                request.getName()
        );


        template.setPrompt(
                request.getPrompt()
        );


        NoteTemplate saved =
                repository.save(template);


        return mapToResponse(saved);

    }





    public void deleteTemplate(Long id){

        repository.deleteById(id);

    }





    private NoteTemplateResponse mapToResponse(
            NoteTemplate template
    ){

        return new NoteTemplateResponse(
                template.getId(),
                template.getName(),
                template.getPrompt(),
                template.isActive(),
                template.getCreatedAt()
        );

    }

}