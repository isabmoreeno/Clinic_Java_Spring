package com.example.clinic.dtos;

import jakarta.validation.constraints.NotBlank;

public record DiseaseRequest(
    @NotBlank(message = "O nome da doença é obrigatório")
    String name,
    @NotBlank(message = "A descrição é obrigatória")
    String description
) {}