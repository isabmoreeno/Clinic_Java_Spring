package com.example.clinic.repositories;

import com.example.clinic.entities.Doctor;

import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {}

