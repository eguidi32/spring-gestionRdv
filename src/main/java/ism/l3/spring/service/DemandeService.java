package ism.l3.spring.service;

import java.util.List;

import ism.l3.spring.entity.DemandeRendezVous;

public interface DemandeService {
    DemandeRendezVous creerDemande(DemandeRendezVous demande);
    List<DemandeRendezVous> listerDemandes();
    List<DemandeRendezVous> listerDemandesPatient(Long patientId);
    DemandeRendezVous findById(Long id);
    DemandeRendezVous modifierDemande(Long id, DemandeRendezVous demande);
    DemandeRendezVous modifierPartiellement(Long id, DemandeRendezVous demande);
    boolean supprimerDemande(Long id);
}
