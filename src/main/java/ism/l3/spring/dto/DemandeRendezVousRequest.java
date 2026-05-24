package ism.l3.spring.dto;

import java.time.LocalDateTime;

import ism.l3.spring.entity.Specialite;
import lombok.Data;

@Data
public class DemandeRendezVousRequest {
    private LocalDateTime dateDemande;
    private String description;
    private Specialite specialite;
    private Long patientId;
}
