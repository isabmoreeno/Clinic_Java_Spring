package com.example.clinic.mappers;

import com.example.clinic.dtos.DoctorRequest;
import com.example.clinic.dtos.DoctorResponse;
import com.example.clinic.entities.Doctor;

public class DoctorMapper {
    public static Doctor toEntity(DoctorRequest request) {
        Doctor entity = new Doctor();
        entity.setName(request.name());
        entity.setSpecialty(request.specialty());
        return entity;
    }

    public static DoctorResponse toDTO(Doctor entity) {
        return new DoctorResponse(
            entity.getId(),
            entity.getName(),
            entity.getSpecialty()
        );
    }
}