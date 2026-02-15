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
@Table(name = "patients")
public class patient {
    @Id  @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idpatient;

    private String firstName;
    private String lastName;
    private String email;


}