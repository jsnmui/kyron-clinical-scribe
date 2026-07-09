package com.kyron.service;

import com.kyron.dto.*;
import com.kyron.entity.*;
import com.kyron.repository.EncounterRepository;
import com.kyron.repository.NoteVersionRepository;
import com.kyron.repository.PatientRepository;
import com.kyron.repository.ProviderRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import com.kyron.repository.NoteTemplateRepository;

import java.util.List;

@Service
public class EncounterService {
    private final AiService aiService;
    private final EncounterRepository encounterRepository;
    private final PatientRepository patientRepository;
    private final ProviderRepository providerRepository;
    private final NoteVersionRepository noteVersionRepository;
    private final NoteTemplateRepository noteTemplateRepository;

    public EncounterService(
            EncounterRepository encounterRepository,
            PatientRepository patientRepository,
            ProviderRepository providerRepository,
            AiService aiService,
            NoteVersionRepository noteVersionRepository,
            NoteTemplateRepository noteTemplateRepository) {

        this.encounterRepository = encounterRepository;
        this.patientRepository = patientRepository;
        this.providerRepository = providerRepository;
        this.aiService = aiService;
        this.noteVersionRepository = noteVersionRepository;
        this.noteTemplateRepository = noteTemplateRepository;
    }

    public EncounterResponse createEncounter(EncounterRequest request) {

        Patient patient =
                patientRepository
                        .findByFirstNameAndLastNameAndDateOfBirth(
                                request.getFirstName(),
                                request.getLastName(),
                                request.getDateOfBirth()
                        )
                        .orElseGet(() -> {

                            Patient newPatient = new Patient();

                            newPatient.setFirstName(
                                    request.getFirstName()
                            );

                            newPatient.setLastName(
                                    request.getLastName()
                            );

                            newPatient.setDateOfBirth(
                                    request.getDateOfBirth()
                            );

                            return patientRepository.save(newPatient);
                        });


        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        String username = authentication.getName();


        Provider provider = providerRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Provider not found"));


        Encounter encounter = new Encounter();

        encounter.setPatient(patient);
        encounter.setProvider(provider);
        encounter.setTranscript(request.getTranscript());



        Encounter savedEncounter = encounterRepository.save(encounter);


        EncounterResponse response = new EncounterResponse();

        response.setId(savedEncounter.getId());

        response.setPatientId(
                savedEncounter.getPatient().getId()
        );

        response.setPatientName(
                savedEncounter.getPatient().getFirstName()
                        + " "
                        + savedEncounter.getPatient().getLastName()
        );

        response.setProviderId(
                savedEncounter.getProvider().getId()
        );

        response.setCreatedAt(
                savedEncounter.getCreatedAt()
        );

        response.setTranscript(
                savedEncounter.getTranscript()
        );

        response.setSubjective(savedEncounter.getSubjective());
        response.setObjective(savedEncounter.getObjective());
        response.setAssessment(savedEncounter.getAssessment());
        response.setPlan(savedEncounter.getPlan());
        response.setUpdatedAt(savedEncounter.getUpdatedAt());

        return response;
    }

    private EncounterResponse mapToResponse(Encounter encounter) {

        EncounterResponse response = new EncounterResponse();

        response.setId(encounter.getId());

        response.setTranscript(
                encounter.getTranscript()
        );

        response.setSubjective(
                encounter.getSubjective()
        );

        response.setObjective(
                encounter.getObjective()
        );

        response.setAssessment(
                encounter.getAssessment()
        );

        response.setPlan(
                encounter.getPlan()
        );

        response.setCreatedAt(
                encounter.getCreatedAt()
        );

        response.setUpdatedAt(
                encounter.getUpdatedAt()
        );


        response.setPatientId(
                encounter.getPatient().getId()
        );

        response.setPatientName(
                encounter.getPatient().getFirstName()
                        + " "
                        + encounter.getPatient().getLastName()
        );


        response.setProviderId(
                encounter.getProvider().getId()
        );

        return response;
    }
    public EncounterResponse generateNote(Long encounterId, Long templateId) {


        Authentication authentication =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication();

        String username = authentication.getName();


        Provider provider =
                providerRepository
                        .findByUsername(username)
                        .orElseThrow(() ->
                                new RuntimeException("Provider not found")
                        );


        Encounter encounter =
                encounterRepository
                        .findByIdAndProviderId(
                                encounterId,
                                provider.getId()
                        )
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Encounter not found or access denied"
                                )
                        );

        Long patientId = encounter.getPatient().getId();


        List<Encounter> history =
                encounterRepository.findByPatientIdAndIdNotOrderByCreatedAtDesc(
                        patientId,
                        encounterId
                );


        NoteTemplate template =
                noteTemplateRepository
                        .findById(templateId)
                        .orElseThrow(() ->
                                new RuntimeException("Template not found")
                        );


        String templatePrompt = template.getPrompt();

        SoapNoteResponse soap =
                aiService.generateSoapNote(
                        encounter.getTranscript(),
                        history,
                        templatePrompt
                );


        encounter.setSubjective(soap.getSubjective());
        encounter.setObjective(soap.getObjective());
        encounter.setAssessment(soap.getAssessment());
        encounter.setPlan(soap.getPlan());


        Encounter saved =
                encounterRepository.save(encounter);

        saveNoteVersion(
                saved,
                saved.getProvider()
        );

        return mapToResponse(saved);
    }

    private void saveNoteVersion(
            Encounter encounter,
            Provider provider
    ) {

        NoteVersion version = new NoteVersion();

        version.setEncounter(encounter);

        version.setSavedBy(provider);


        int nextVersion =
                noteVersionRepository
                        .findTopByEncounterIdOrderByVersionNumberDesc(
                                encounter.getId()
                        )
                        .map(v -> v.getVersionNumber() + 1)
                        .orElse(1);


        version.setVersionNumber(nextVersion);


        String soapJson = """
            {
              "subjective": "%s",
              "objective": "%s",
              "assessment": "%s",
              "plan": "%s"
            }
            """.formatted(
                encounter.getSubjective(),
                encounter.getObjective(),
                encounter.getAssessment(),
                encounter.getPlan()
        );


        version.setSoapNote(soapJson);


        noteVersionRepository.save(version);
    }

    public List<NoteVersionResponse> getVersionHistory(Long encounterId){
        Authentication authentication =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication();


        String username = authentication.getName();



        Provider provider =
                providerRepository
                        .findByUsername(username)
                        .orElseThrow(() ->
                                new RuntimeException("Provider not found")
                        );



        Encounter encounter =
                encounterRepository
                        .findByIdAndProviderId(
                                encounterId,
                                provider.getId()
                        )
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Encounter not found or access denied"
                                )
                        );



        return noteVersionRepository
                .findByEncounterIdOrderByVersionNumberDesc(
                        encounter.getId()
                )
                .stream()
                .map(version -> {

                    NoteVersionResponse response =
                            new NoteVersionResponse();


                    response.setVersionNumber(
                            version.getVersionNumber()
                    );


                    response.setSoapNote(
                            version.getSoapNote()
                    );


                    response.setCreatedAt(
                            version.getCreatedAt()
                    );


                    if(version.getSavedBy()!=null){

                        response.setSavedBy(
                                version.getSavedBy().getUsername()
                        );

                    }


                    return response;

                })
                .toList();
    }

    public EncounterResponse updateNote(
            Long id,
            SoapNoteRequest request
    ){

        Encounter encounter =
                encounterRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException("Encounter not found")
                        );


        encounter.setSubjective(
                request.getSubjective()
        );

        encounter.setObjective(
                request.getObjective()
        );

        encounter.setAssessment(
                request.getAssessment()
        );

        encounter.setPlan(
                request.getPlan()
        );


        Encounter saved =
                encounterRepository.save(encounter);


        saveNoteVersion(
                saved,
                saved.getProvider()
        );


        return mapToResponse(saved);
    }

    public List<EncounterResponse> getProviderEncounters(String username) {


        Provider provider =
                providerRepository
                        .findByUsername(username)
                        .orElseThrow(() ->
                                new RuntimeException("Provider not found")
                        );


        return encounterRepository
                .findByProviderIdOrderByCreatedAtDesc(provider.getId())
                .stream()
                .map(this::mapToResponse)
                .toList();

    }


    public EncounterResponse getEncounter(Long id) {

        Encounter encounter = encounterRepository
                .findById(id)
                .orElseThrow(
                        () -> new RuntimeException("Encounter not found")
                );

        EncounterResponse response = new EncounterResponse();

        response.setId(encounter.getId());

        response.setTranscript(
                encounter.getTranscript()
        );

        response.setSubjective(
                encounter.getSubjective()
        );

        response.setObjective(
                encounter.getObjective()
        );

        response.setAssessment(
                encounter.getAssessment()
        );

        response.setPlan(
                encounter.getPlan()
        );

        response.setCreatedAt(
                encounter.getCreatedAt()
        );

        response.setUpdatedAt(
                encounter.getUpdatedAt()
        );


        response.setPatientId(
                encounter.getPatient().getId()
        );

        response.setPatientName(
                encounter.getPatient().getFirstName()
                        + " "
                        + encounter.getPatient().getLastName()
        );


        response.setProviderId(
                encounter.getProvider().getId()
        );


        return response;
    }

}