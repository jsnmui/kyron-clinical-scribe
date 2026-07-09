package com.kyron.controller;

import com.kyron.entity.Patient;
import com.kyron.service.PatientService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/provider/patients")
public class PatientController {

    private final PatientService service;


    public PatientController(PatientService service){
        this.service = service;
    }


    @GetMapping("/search")
    public List<Patient> search(
            @RequestParam String lastName){

        return service.search(lastName);
    }
}