package com.example.repositories;

import com.example.entities.medecin;
import org.springframework.data.jpa.repository.JpaRepository;

public interface medecinRepository extends JpaRepository<medecin, Long> {
}
