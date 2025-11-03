package com.example.clinic.dtos;

public record DoctorResponse(
    Long id,
    String name,
    String specialty
) {}