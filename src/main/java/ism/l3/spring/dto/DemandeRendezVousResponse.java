package ism.l3.spring.dto;

import java.time.LocalDateTime;

import ism.l3.spring.entity.Specialite;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class DemandeRendezVousResponse {
    private Long id;
    private LocalDateTime dateDemande;
    private String description;
    private Specialite specialite;
    private Long patientId;
    private String patientNomComplet;
}
