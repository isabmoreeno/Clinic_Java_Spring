package com.example.clinic.entities;

import jakarta.persistence.*;
import java.util.Set;

@Entity
@Table(name = "tbl_doctor")
public class Doctor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String name;
    private String specialty;

    // Relacionamento: Médico atende vários Pacientes
    @OneToMany(mappedBy = "doctor")
    private Set<Patient> patients;

    // Construtores
    public Doctor() {}
    public Doctor(Long id, String name, String specialty) {
        this.id = id;
        this.name = name;
        this.specialty = specialty;
    }

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSpecialty() { return specialty; }
    public void setSpecialty(String specialty) { this.specialty = specialty; }
    public Set<Patient> getPatients() { return patients; }
    public void setPatients(Set<Patient> patients) { this.patients = patients; }
}