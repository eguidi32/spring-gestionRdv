package ism.l3.spring.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record PatientRequest(
    @NotBlank(message = "Le nom est obligatoire")
    String nom,

    @NotBlank(message = "Le prénom est obligatoire")
    String prenom,

    @NotBlank(message = "Le téléphone est obligatoire")
    @Pattern(regexp = "^[0-9+ ]{7,20}$", message = "Le téléphone est invalide")
    String telephone,

    @NotBlank(message = "L'email est obligatoire")
    @Email(message = "L'email est invalide")
    String email
) {
}
