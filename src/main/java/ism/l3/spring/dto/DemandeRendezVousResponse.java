package ism.l3.spring.dto;

import ism.l3.spring.entity.Specialite;

public record DemandeRendezVousResponse(
    Long id,
    String numero,
    String date,
    String heureDebut,
    String heureFin,
    String dateDemande,
    String description,
    Specialite specialite,
    Long patientId,
    String patientNomComplet
) {
}
