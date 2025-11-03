package com.example.clinic.services;

import com.example.clinic.dtos.DiseaseRequest;
import com.example.clinic.dtos.DiseaseResponse;
import com.example.clinic.entities.Disease;
import com.example.clinic.mappers.DiseaseMapper;
import com.example.clinic.repositories.DiseaseRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DiseaseService {

    @Autowired
    private DiseaseRepository repository;

    // GET ALL
    public List<DiseaseResponse> findAll() {
        return repository.findAll().stream()
                .map(DiseaseMapper::toDTO)
                .toList();
    }

    // GET BY ID
    public DiseaseResponse findById(Long id) {
        return repository.findById(id)
                .map(DiseaseMapper::toDTO)
                .orElseThrow(() -> new EntityNotFoundException("Doença não encontrada, ID: " + id));
    }

    // POST
    public DiseaseResponse save(DiseaseRequest request) {
        Disease entity = DiseaseMapper.toEntity(request);
        entity = repository.save(entity);
        return DiseaseMapper.toDTO(entity);
    }

    // PUT
    public DiseaseResponse update(Long id, DiseaseRequest request) {
        Disease entity = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Doença não encontrada para atualização, ID: " + id));
        
        entity.setName(request.name());
        entity.setDescription(request.description());
        
        entity = repository.save(entity);
        return DiseaseMapper.toDTO(entity);
    }

    // DELETE BY ID
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new EntityNotFoundException("Doença não encontrada para remoção, ID: " + id);
        }
        repository.deleteById(id);
    }
}