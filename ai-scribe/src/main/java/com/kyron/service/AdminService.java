package com.kyron.service;


import com.kyron.dto.ProviderRequest;
import com.kyron.dto.ProviderResponse;
import com.kyron.entity.Provider;
import com.kyron.repository.ProviderRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;



@Service
public class AdminService {


    private final ProviderRepository providerRepository;

    private final PasswordEncoder passwordEncoder;



    public AdminService(
            ProviderRepository providerRepository,
            PasswordEncoder passwordEncoder
    ){

        this.providerRepository = providerRepository;
        this.passwordEncoder = passwordEncoder;

    }




    public ProviderResponse createProvider(
            ProviderRequest request
    ){


        Provider provider = new Provider();


        provider.setUsername(
                request.getUsername()
        );


        provider.setPassword(
                passwordEncoder.encode(
                        request.getPassword()
                )
        );


        provider.setRole(
                request.getRole()
        );


        provider.setActive(true);



        Provider saved =
                providerRepository.save(provider);



        ProviderResponse response =
                new ProviderResponse();



        response.setId(
                saved.getId()
        );


        response.setUsername(
                saved.getUsername()
        );


        response.setRole(
                saved.getRole()
        );


        response.setActive(
                saved.isActive()
        );


        return response;

    }

}