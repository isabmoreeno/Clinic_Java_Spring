package com.example.clinic.services;

import com.example.clinic.dtos.DoctorRequest;
import com.example.clinic.dtos.DoctorResponse;
import com.example.clinic.entities.Doctor;
import com.example.clinic.mappers.DoctorMapper;
import com.example.clinic.repositories.DoctorRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DoctorService {

    @Autowired
    private DoctorRepository repository;

    // GET ALL
    public List<DoctorResponse> findAll() {
        return repository.findAll().stream()
                .map(DoctorMapper::toDTO)
                .toList();
    }

    // GET BY ID
    public DoctorResponse findById(Long id) {
        return repository.findById(id)
                .map(DoctorMapper::toDTO)
                .orElseThrow(() -> new EntityNotFoundException("Médico não encontrado, ID: " + id));
    }

    // POST
    public DoctorResponse save(DoctorRequest request) {
        Doctor entity = DoctorMapper.toEntity(request);
        entity = repository.save(entity);
        return DoctorMapper.toDTO(entity);
    }

    // PUT
    public DoctorResponse update(Long id, DoctorRequest request) {
        Doctor entity = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Médico não encontrado para atualização, ID: " + id));
        
        entity.setName(request.name());
        entity.setSpecialty(request.specialty());
        
        entity = repository.save(entity);
        return DoctorMapper.toDTO(entity);
    }

    // DELETE BY ID
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new EntityNotFoundException("Médico não encontrado para remoção, ID: " + id);
        }
        repository.deleteById(id);
    }
}