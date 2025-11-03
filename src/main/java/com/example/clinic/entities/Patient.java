package com.example.clinic.entities;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "tbl_patient")
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String name;
    private Integer age;

    // Relacionamento: Paciente tem um Médico principal
    @ManyToOne
    @JoinColumn(name = "doctor_id") // Coluna na tabela Patient que referencia Doctor
    private Doctor doctor;

    // Relacionamento: Paciente pode ter várias Doenças
    @ManyToMany
    @JoinTable(
        name = "patient_disease",
        joinColumns = @JoinColumn(name = "patient_id"),
        inverseJoinColumns = @JoinColumn(name = "disease_id")
    )
    private Set<Disease> diseases = new HashSet<>();

    // Construtores
    public Patient() {}
    public Patient(Long id, String name, Integer age, Doctor doctor) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.doctor = doctor;
    }

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }
    public Doctor getDoctor() { return doctor; }
    public void setDoctor(Doctor doctor) { this.doctor = doctor; }
    public Set<Disease> getDiseases() { return diseases; }
    public void setDiseases(Set<Disease> diseases) { this.diseases = diseases; }
}