package ism.l3.spring.mapper;

import org.springframework.stereotype.Component;

import ism.l3.spring.dto.DemandeRendezVousRequest;
import ism.l3.spring.dto.DemandeRendezVousResponse;
import ism.l3.spring.entity.DemandeRendezVous;
import ism.l3.spring.entity.Patient;

@Component
public class DemandeRendezVousMapper {

    public DemandeRendezVous toEntity(DemandeRendezVousRequest request, Patient patient) {
        DemandeRendezVous demande = new DemandeRendezVous();
        demande.setDateDemande(request.getDateDemande());
        demande.setDescription(request.getDescription());
        demande.setSpecialite(request.getSpecialite());
        demande.setPatient(patient);
        return demande;
    }

    public DemandeRendezVousResponse toResponse(DemandeRendezVous demande) {
        Patient patient = demande.getPatient();
        String nomComplet = patient == null ? null : patient.getPrenom() + " " + patient.getNom();
        Long patientId = patient == null ? null : patient.getId();

        return new DemandeRendezVousResponse(
                demande.getId(),
                demande.getDateDemande(),
                demande.getDescription(),
                demande.getSpecialite(),
                patientId,
                nomComplet);
    }
}
