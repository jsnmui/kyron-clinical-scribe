package com.kyron.controller;


import com.kyron.dto.AdminEncounterResponse;
import com.kyron.dto.ProviderRequest;
import com.kyron.dto.ProviderResponse;
import com.kyron.entity.Provider;
import com.kyron.repository.ProviderRepository;
import com.kyron.repository.EncounterRepository;
import com.kyron.service.AdminService;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/admin")
public class AdminController {


    private final ProviderRepository providerRepository;
    private final EncounterRepository encounterRepository;
    private final AdminService adminService;


    public AdminController(
            ProviderRepository providerRepository,
            EncounterRepository encounterRepository,
            AdminService adminService
    ) {

        this.providerRepository = providerRepository;
        this.encounterRepository = encounterRepository;
        this.adminService = adminService;
    }

    @GetMapping("/providers")
    public List<ProviderResponse> getProviders(){

        return providerRepository.findAll()
                .stream()
                .map(provider -> {

                    ProviderResponse response =
                            new ProviderResponse();

                    response.setId(provider.getId());

                    response.setUsername(
                            provider.getUsername()
                    );

                    response.setRole(
                            provider.getRole()
                    );

                    response.setActive(
                            provider.isActive()
                    );

                    return response;

                })
                .toList();

    }



    @GetMapping("/encounters")
    public List<AdminEncounterResponse> getEncounters(){


        return encounterRepository.findAll()
                .stream()
                .map(encounter -> {


                    AdminEncounterResponse response =
                            new AdminEncounterResponse();


                    response.setId(
                            encounter.getId()
                    );


                    response.setPatientName(
                            encounter.getPatient()
                                    .getFirstName()
                                    + " "
                                    +
                                    encounter.getPatient()
                                            .getLastName()
                    );


                    response.setProviderName(
                            encounter.getProvider()
                                    .getUsername()
                    );


                    response.setCreatedAt(
                            encounter.getCreatedAt()
                    );


                    if(encounter.getSubjective() != null){
                        response.setStatus("Completed");
                    }
                    else{
                        response.setStatus("Draft");
                    }


                    return response;


                })
                .toList();

    }


    @PutMapping("/providers/{id}/deactivate")
    public Provider deactivateProvider(
            @PathVariable Long id
    ){

        Provider provider =
                providerRepository.findById(id)
                        .orElseThrow();


        provider.setActive(false);


        return providerRepository.save(provider);

    }


    @PostMapping("/providers")
    public ProviderResponse addProvider(
            @RequestBody ProviderRequest request
    ){
        return adminService.createProvider(request);
    }
}