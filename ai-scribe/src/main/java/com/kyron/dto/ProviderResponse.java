package com.kyron.dto;

import lombok.Data;

@Data
public class ProviderResponse {

    private Long id;

    private String username;

    private String role;

    private boolean active;

}