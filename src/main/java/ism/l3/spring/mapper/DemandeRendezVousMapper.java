package ism.l3.spring.mapper;

import java.time.LocalDateTime;

import org.springframework.stereotype.Component;

import ism.l3.spring.dto.DemandeRendezVousRequest;
import ism.l3.spring.dto.DemandeRendezVousResponse;
import ism.l3.spring.entity.DemandeRendezVous;
import ism.l3.spring.entity.Patient;

@Component
public class DemandeRendezVousMapper {

    private final DateMapper dateMapper;

    public DemandeRendezVousMapper(DateMapper dateMapper) {
        this.dateMapper = dateMapper;
    }

    public DemandeRendezVous toEntity(DemandeRendezVousRequest request, Patient patient) {
        LocalDateTime dateDemande = request.dateDemande();
        if (dateDemande == null && request.date() != null && request.heureDebut() != null) {
            dateDemande = LocalDateTime.of(request.date(), request.heureDebut());
        }

        return DemandeRendezVous.builder()
                .numero(request.numero())
                .date(request.date())
                .heureDebut(request.heureDebut())
                .heureFin(request.heureFin())
                .dateDemande(dateDemande)
                .description(request.description())
                .specialite(request.specialite())
                .patient(patient)
                .build();
    }

    public DemandeRendezVousResponse toResponse(DemandeRendezVous demande) {
        Patient patient = demande.getPatient();
        String nomComplet = patient == null ? null : patient.getPrenom() + " " + patient.getNom();
        Long patientId = patient == null ? null : patient.getId();

        return new DemandeRendezVousResponse(
                demande.getId(),
                demande.getNumero(),
                dateMapper.toFrenchDate(demande.getDate()),
                dateMapper.toFrenchTime(demande.getHeureDebut()),
                dateMapper.toFrenchTime(demande.getHeureFin()),
                dateMapper.toFrenchDateTime(demande.getDateDemande()),
                demande.getDescription(),
                demande.getSpecialite(),
                patientId,
                nomComplet);
    }
}
