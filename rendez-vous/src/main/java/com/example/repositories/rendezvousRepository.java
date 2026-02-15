package com.example.repositories;

import com.example.entities.rendezvous;
import org.springframework.data.jpa.repository.JpaRepository;

public interface rendezvousRepository extends
        JpaRepository<rendezvous, Long> {
}
