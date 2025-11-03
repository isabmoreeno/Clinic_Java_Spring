package com.example.clinic.dtos;

public record DiseaseResponse(
    Long id,
    String name,
    String description
    // Não incluímos a lista de Pacientes aqui para evitar loops infinitos (recursão)
) {}