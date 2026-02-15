package com.example.entities;

import jakarta.persistence.*;
import lombok.*;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@Entity
@Table(name = "medecins")
public class medecin {
    @Id  @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idmedecin;

    private String fName;
    private String lName;
    private String specialite;


}