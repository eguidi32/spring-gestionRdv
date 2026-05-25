package ism.l3.spring.dto;

import java.time.LocalDateTime;

import ism.l3.spring.entity.Specialite;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class DemandeRendezVousRequest {
    @NotNull(message = "La date de demande est obligatoire")
    private LocalDateTime dateDemande;

    @NotBlank(message = "La description est obligatoire")
    private String description;

    @NotNull(message = "La spécialité est obligatoire")
    private Specialite specialite;

    @NotNull(message = "Le patient est obligatoire")
    private Long patientId;
}
