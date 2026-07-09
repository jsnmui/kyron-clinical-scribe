package com.kyron.auth;



import com.kyron.dto.LoginRequest;
import com.kyron.dto.LoginResponse;
import com.kyron.dto.RegisterRequest;
import com.kyron.entity.Provider;
import com.kyron.repository.ProviderRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final ProviderRepository providerRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager manager;
    private final JwtService jwtService;

    public AuthController(
            AuthenticationManager manager,
            JwtService jwtService,
            ProviderRepository providerRepository,
            PasswordEncoder passwordEncoder){

        this.manager = manager;
        this.jwtService = jwtService;
        this.providerRepository = providerRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/register")
    public String register(
            @RequestBody RegisterRequest request){

        if(providerRepository
                .findByUsername(request.getUsername())
                .isPresent()){

            throw new RuntimeException(
                    "Username already exists"
            );
        }


        Provider provider = new Provider();

        provider.setUsername(
                request.getUsername()
        );

        provider.setPassword(
                passwordEncoder.encode(
                        request.getPassword()
                )
        );

        provider.setRole("PROVIDER");

        providerRepository.save(provider);


        return "Registration successful";
    }

    @PostMapping("/login")
    public LoginResponse login(
            @RequestBody LoginRequest request){


        Authentication authentication =
                manager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                request.getUsername(),
                                request.getPassword()
                        )
                );


        String token =
                jwtService.generateToken(
                        request.getUsername()
                );

        Provider provider =
                providerRepository
                        .findByUsername(request.getUsername())
                        .orElseThrow();

        return new LoginResponse(token, provider.getRole(), provider.getId(),
                provider.getUsername());
    }
}