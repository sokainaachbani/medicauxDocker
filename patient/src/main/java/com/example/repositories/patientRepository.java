package com.example.repositories;

import com.example.entities.patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface patientRepository extends JpaRepository<patient, Long> {
}
