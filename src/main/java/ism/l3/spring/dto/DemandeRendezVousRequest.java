package ism.l3.spring.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import ism.l3.spring.entity.Specialite;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record DemandeRendezVousRequest(
    @NotBlank(message = "Le numéro est obligatoire")
    @Size(max = 30, message = "Le numéro ne doit pas dépasser 30 caractères")
    String numero,

    @NotNull(message = "La date est obligatoire")
    LocalDate date,

    @NotNull(message = "L'heure de début est obligatoire")
    LocalTime heureDebut,

    @NotNull(message = "L'heure de fin est obligatoire")
    LocalTime heureFin,

    LocalDateTime dateDemande,

    @NotBlank(message = "La description est obligatoire")
    String description,

    @NotNull(message = "La spécialité est obligatoire")
    Specialite specialite,

    @NotNull(message = "Le patient est obligatoire")
    Long patientId
) {
}
