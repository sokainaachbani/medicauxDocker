package com.example.modele;

import lombok.*;

@Getter @Setter
@ToString @NoArgsConstructor @AllArgsConstructor
@Builder


public class patient {
    private Long idpatient;
    private String firstName;
    private String lastName;
    private String email;
}