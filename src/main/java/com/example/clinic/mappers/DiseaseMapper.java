package com.example.clinic.mappers;

import com.example.clinic.dtos.DiseaseRequest;
import com.example.clinic.dtos.DiseaseResponse;
import com.example.clinic.entities.Disease;

public class DiseaseMapper {
    public static Disease toEntity(DiseaseRequest request) {
        Disease entity = new Disease();
        entity.setName(request.name());
        entity.setDescription(request.description());
        return entity;
    }

    public static DiseaseResponse toDTO(Disease entity) {
        return new DiseaseResponse(
            entity.getId(),
            entity.getName(),
            entity.getDescription()
        );
    }
}