package ism.l3.spring.service;

import java.util.List;

import ism.l3.spring.entity.DemandeRendezVous;

public interface DemandeService {
    DemandeRendezVous creerDemande(DemandeRendezVous demande);
    List<DemandeRendezVous> listerDemandes();
}
