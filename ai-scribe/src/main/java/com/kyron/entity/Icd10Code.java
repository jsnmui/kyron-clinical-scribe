package com.kyron.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "icd10_code")
@Data
public class Icd10Code {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String code;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String description;
}