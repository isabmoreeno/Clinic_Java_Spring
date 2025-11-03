package com.example.clinic.dtos;

import java.util.Set;

public record PatientResponse(
    Long id,
    String name,
    Integer age,
    DoctorResponse doctor, // Usando o DTO de Saída do Doctor
    Set<DiseaseResponse> diseases // Usando o DTO de Saída do Disease (Simplificado)
) {}