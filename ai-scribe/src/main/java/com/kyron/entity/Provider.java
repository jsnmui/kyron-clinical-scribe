package com.kyron.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "provider")
@Data
public class Provider {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(unique = true, nullable = false)
    private String username;


    @Column(nullable = false)
    private String password;


    @Column(nullable = false)
    private String role;

    @Column(nullable=false)
    private boolean active = true;


    @OneToMany(mappedBy = "provider")
    @JsonIgnore
    private List<Encounter> encounters = new ArrayList<>();
}