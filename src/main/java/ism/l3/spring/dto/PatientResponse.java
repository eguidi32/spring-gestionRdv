package ism.l3.spring.dto;

import java.time.LocalDateTime;

public record PatientResponse(
    Long id,
    String nom,
    String prenom,
    String telephone,
    String email,
    LocalDateTime dateCreation
) {
}
