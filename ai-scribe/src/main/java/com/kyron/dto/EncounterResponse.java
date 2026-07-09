package com.kyron.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class EncounterResponse {

    private Long id;

    private String transcript;

    private String subjective;

    private String objective;

    private String assessment;

    private String plan;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private Long patientId;

    private String patientName;

    private Long providerId;
}