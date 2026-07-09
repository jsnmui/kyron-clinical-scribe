package com.kyron.dto;

import lombok.Data;

@Data
public class NoteTemplateRequest {

    private String name;

    private String prompt;

}