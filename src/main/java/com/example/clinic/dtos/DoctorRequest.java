package com.example.clinic.dtos;

import jakarta.validation.constraints.NotBlank;
public record DoctorRequest(
    @NotBlank(message = "O nome é obrigatório")
    String name,
    @NotBlank(message = "A especialidade é obrigatória")
    String specialty
) {}