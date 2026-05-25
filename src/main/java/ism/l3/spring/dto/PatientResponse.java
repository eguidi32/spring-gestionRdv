package ism.l3.spring.dto;

public record PatientResponse(
    Long id,
    String nom,
    String prenom,
    String telephone,
    String email,
    String dateCreation
) {
}
