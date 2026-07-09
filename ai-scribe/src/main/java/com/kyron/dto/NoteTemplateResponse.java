package com.kyron.dto;


import lombok.Data;

import java.time.LocalDateTime;

@Data
public class NoteTemplateResponse {

    private Long id;

    private String name;

    private String prompt;

    private boolean active;

    private LocalDateTime createdAt;


    public NoteTemplateResponse(
            Long id,
            String name,
            String prompt,
            boolean active,
            LocalDateTime createdAt
    ) {

        this.id = id;
        this.name = name;
        this.prompt = prompt;
        this.active = active;
        this.createdAt = createdAt;
    }

}