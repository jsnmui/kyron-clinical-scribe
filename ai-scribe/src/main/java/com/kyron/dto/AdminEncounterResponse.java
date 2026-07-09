package com.kyron.dto;

import lombok.Data;

import java.time.LocalDateTime;


@Data
public class AdminEncounterResponse {


    private Long id;


    private String patientName;


    private String providerName;


    private LocalDateTime createdAt;


    private String status;

}