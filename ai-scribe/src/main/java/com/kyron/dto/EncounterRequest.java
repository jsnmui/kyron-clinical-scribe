package com.kyron.dto;

import lombok.Data;

import java.time.LocalDate;


@Data
public class EncounterRequest {

    private String firstName;

    private String lastName;

    private LocalDate dateOfBirth;

    private String transcript;


}