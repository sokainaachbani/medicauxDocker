package com.example.entities;

import com.example.modele.medecin;
import com.example.modele.patient;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class rendezvous {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idrendezvous;
    private  Long idpatient;
    @Transient
    private patient patient;
    private Long idmedecin;
    @Transient
    private medecin medecin;
    private LocalDate daterendezvous;
    private LocalTime heurerendezvous;
}
