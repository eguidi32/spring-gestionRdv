package ism.l3.spring.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import ism.l3.spring.entity.Specialite;

public record DemandeRendezVousResponse(
    Long id,
    String numero,
    LocalDate date,
    LocalTime heureDebut,
    LocalTime heureFin,
    LocalDateTime dateDemande,
    String description,
    Specialite specialite,
    Long patientId,
    String patientNomComplet
) {
}
