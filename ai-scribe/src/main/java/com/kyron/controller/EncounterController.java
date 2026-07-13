package com.kyron.controller;

import com.kyron.dto.*;
import com.kyron.service.EncounterService;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;


import java.util.List;

@RestController
@RequestMapping("/api/provider/encounters")
public class EncounterController {

    private final EncounterService service;

    public EncounterController(EncounterService service) {
        this.service = service;
    }

    @PostMapping
    public EncounterResponse create(@RequestBody EncounterRequest request) {
        return service.createEncounter(request);
    }

    @PostMapping("/{id}/generate")
    public EncounterResponse generateNote(@PathVariable Long id,  @RequestParam Long templateId) {
        return service.generateNote(id,templateId);
    }

    @GetMapping("/{encounterId}/versions")
    public List<NoteVersionResponse> getVersions(
            @PathVariable Long encounterId
    ) {
         return service.getVersionHistory(encounterId);
    }



    @GetMapping
    public List<EncounterResponse> getProviderEncounters() {

        Authentication authentication =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication();

        String username = authentication.getName();

        return service.getProviderEncounters(username);
    }

    @GetMapping("/{id}")
    public EncounterResponse getEncounter(
            @PathVariable Long id
    ) {

        return service.getEncounter(id);

    }

    @PutMapping("/{id}")
    public EncounterResponse updateEncounter(
            @PathVariable Long id,
            @RequestBody SoapNoteRequest request
    ){

        return  service.updateNote(id, request);

    }

    @GetMapping("/draft")
    public EncounterResponse getLatestDraft() {

        return service.getLatestDraft();

    }

    @PutMapping("/{id}/draft")
    public EncounterResponse saveDraft(
            @PathVariable Long id,
            @RequestBody DraftRequest request
    ) {

        return service.saveDraft(id, request);

    }


    @PostMapping("/{id}/finalize")
    public EncounterResponse finalizeDraft(
            @PathVariable Long id
    ) {

        return service.finalizeDraft(id);

    }


    @PostMapping("/{id}/versions")
    public void createVersion(
            @PathVariable Long id
    ) {

        service.createVersion(id);

    }
}