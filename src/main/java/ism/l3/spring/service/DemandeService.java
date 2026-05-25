package ism.l3.spring.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import ism.l3.spring.entity.DemandeRendezVous;

public interface DemandeService {
    DemandeRendezVous creerDemande(DemandeRendezVous demande);
    List<DemandeRendezVous> listerDemandes();
    Page<DemandeRendezVous> listerDemandes(Pageable pageable);
    List<DemandeRendezVous> listerDemandesPatient(Long patientId);
    Page<DemandeRendezVous> listerDemandesPatient(Long patientId, Pageable pageable);
    DemandeRendezVous findById(Long id);
    DemandeRendezVous modifierDemande(Long id, DemandeRendezVous demande);
    DemandeRendezVous modifierPartiellement(Long id, DemandeRendezVous demande);
    boolean supprimerDemande(Long id);
}
