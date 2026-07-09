package com.kyron.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;


@Entity
@Table(
        name = "patient",
        indexes = {
                @Index(
                        name = "idx_patient_name_dob",
                        columnList = "first_name,last_name,dob"
                )
        }
)
@Data
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(name = "first_name", nullable = false)
    private String firstName;


    @Column(name = "last_name", nullable = false)
    private String lastName;


    @Column(name = "dob", nullable = false)
    private LocalDate dateOfBirth;


}