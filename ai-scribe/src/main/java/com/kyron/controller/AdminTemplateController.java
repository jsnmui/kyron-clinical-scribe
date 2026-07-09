package com.kyron.controller;


import com.kyron.dto.NoteTemplateRequest;
import com.kyron.dto.NoteTemplateResponse;
import com.kyron.service.TemplateService;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/admin/templates")
public class AdminTemplateController {


    private final TemplateService templateService;


    public AdminTemplateController(
            TemplateService templateService
    ){

        this.templateService = templateService;

    }



    @PostMapping
    public NoteTemplateResponse createTemplate(
            @RequestBody NoteTemplateRequest request
    ){

        return templateService.createTemplate(request);

    }




    @GetMapping
    public List<NoteTemplateResponse> getTemplates(){

        return templateService.getTemplates();

    }





    @PutMapping("/{id}")
    public NoteTemplateResponse updateTemplate(
            @PathVariable Long id,
            @RequestBody NoteTemplateRequest request
    ){

        return templateService.updateTemplate(
                id,
                request
        );

    }





    @DeleteMapping("/{id}")
    public void deleteTemplate(
            @PathVariable Long id
    ){

        templateService.deleteTemplate(id);

    }

}