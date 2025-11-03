package com.example.clinic.repositories;

import com.example.clinic.entities.Disease;

import org.springframework.data.jpa.repository.JpaRepository;

public interface DiseaseRepository extends JpaRepository<Disease, Long> {}