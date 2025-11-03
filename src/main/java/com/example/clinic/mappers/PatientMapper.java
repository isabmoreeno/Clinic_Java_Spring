package com.example.clinic.mappers;

import com.example.clinic.dtos.PatientResponse;
import com.example.clinic.entities.Patient;
import java.util.stream.Collectors;
import java.util.Set; 

public class PatientMapper {
    public static PatientResponse toDTO(Patient entity) {
        // Converte o Set<Disease> para Set<DiseaseResponse>
        Set<com.example.clinic.dtos.DiseaseResponse> diseaseResponses = entity.getDiseases().stream()
                .map(DiseaseMapper::toDTO)
                .collect(Collectors.toSet());

        return new PatientResponse(
            entity.getId(),
            entity.getName(),
            entity.getAge(),
            DoctorMapper.toDTO(entity.getDoctor()),
            diseaseResponses
        );
    }
}