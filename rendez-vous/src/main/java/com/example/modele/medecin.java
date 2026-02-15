package com.example.modele;
import lombok.*;

@Getter @Setter
@ToString @NoArgsConstructor @AllArgsConstructor
@Builder


public class medecin {
    private Long idmedecin;
    private String fName;
    private String lName;
    private String specialite;
}