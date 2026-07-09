package com.kyron.auth;
import com.kyron.entity.Provider;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.List;

public class CustomUserDetails implements UserDetails {

    private final Provider provider;

    public CustomUserDetails(Provider provider) {
        this.provider = provider;
    }


    @Override
    public List<SimpleGrantedAuthority> getAuthorities() {

        return List.of(
                new SimpleGrantedAuthority(
                        "ROLE_" + provider.getRole()
                )
        );
    }


    @Override
    public String getPassword() {
        return provider.getPassword();
    }


    @Override
    public String getUsername() {
        return provider.getUsername();
    }


    @Override
    public boolean isEnabled() {
        return provider.isActive();
    }
}