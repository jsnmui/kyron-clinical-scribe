package com.kyron.dto;

import lombok.Data;

import java.time.LocalDateTime;
@Data
public class NoteVersionResponse {

    private Integer versionNumber;
    private String soapNote;
    private String savedBy;
    private LocalDateTime createdAt;

}