package com.example.clinic.services;

import com.example.clinic.dtos.PatientRequest;
import com.example.clinic.dtos.PatientResponse;
import com.example.clinic.entities.Doctor;
import com.example.clinic.entities.Disease;
import com.example.clinic.entities.Patient;
import com.example.clinic.mappers.PatientMapper;
import com.example.clinic.repositories.DoctorRepository;
import com.example.clinic.repositories.DiseaseRepository;
import com.example.clinic.repositories.PatientRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class PatientService {

    @Autowired
    private PatientRepository patientRepository;
    @Autowired
    private DoctorRepository doctorRepository;
    @Autowired
    private DiseaseRepository diseaseRepository;

    // Método auxiliar para buscar entidades por ID e lançar 404
    private Doctor getDoctor(Long doctorId) {
        return doctorRepository.findById(doctorId)
                .orElseThrow(() -> new EntityNotFoundException("Médico não encontrado, ID: " + doctorId));
    }
    private Set<Disease> getDiseases(Set<Long> diseaseIds) {
        if (diseaseIds == null || diseaseIds.isEmpty()) return Set.of();
        
        // Busca todas as doenças pelos IDs
        List<Disease> diseases = diseaseRepository.findAllById(diseaseIds);
        
        // Verifica se todas as doenças foram encontradas (se o número de IDs bater com o número de entidades)
        if (diseases.size() != diseaseIds.size()) {
             // Lançaria uma exceção mais específica aqui se a prova exigir
             throw new EntityNotFoundException("Uma ou mais IDs de Doença são inválidos.");
        }
        return diseases.stream().collect(Collectors.toSet());
    }

    // GET ALL
    public List<PatientResponse> findAll() {
        return patientRepository.findAll().stream()
                .map(PatientMapper::toDTO)
                .toList();
    }

    // GET BY ID
    public PatientResponse findById(Long id) {
        return patientRepository.findById(id)
                .map(PatientMapper::toDTO)
                .orElseThrow(() -> new EntityNotFoundException("Paciente não encontrado, ID: " + id));
    }

    // POST
    public PatientResponse save(PatientRequest request) {
        Patient entity = new Patient();
        entity.setName(request.name());
        entity.setAge(request.age());
        
        // Relacionamento ManyToOne
        entity.setDoctor(getDoctor(request.doctorId()));
        
        // Relacionamento ManyToMany
        entity.setDiseases(getDiseases(request.diseaseIds()));
        
        entity = patientRepository.save(entity);
        return PatientMapper.toDTO(entity);
    }

    // PUT
    public PatientResponse update(Long id, PatientRequest request) {
        Patient entity = patientRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Paciente não encontrado para atualização, ID: " + id));
        
        entity.setName(request.name());
        entity.setAge(request.age());

        // Atualiza relacionamentos
        entity.setDoctor(getDoctor(request.doctorId()));
        entity.setDiseases(getDiseases(request.diseaseIds()));
        
        entity = patientRepository.save(entity);
        return PatientMapper.toDTO(entity);
    }

    // DELETE BY ID
    public void delete(Long id) {
        if (!patientRepository.existsById(id)) {
            throw new EntityNotFoundException("Paciente não encontrado para remoção, ID: " + id);
        }
        patientRepository.deleteById(id);
    }
}