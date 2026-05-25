package ism.l3.spring.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import ism.l3.spring.entity.DemandeRendezVous;
import ism.l3.spring.exception.ResourceNotFoundException;
import ism.l3.spring.repository.DemandeRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DemandeServiceImpl implements DemandeService {

    private final DemandeRepository demandeRepository;

    @Override
    public DemandeRendezVous creerDemande(DemandeRendezVous demande) {
        return demandeRepository.save(demande);
    }

    @Override
    public List<DemandeRendezVous> listerDemandes() {
        return demandeRepository.findAll();
    }

    @Override
    public Page<DemandeRendezVous> listerDemandes(Pageable pageable) {
        return demandeRepository.findAll(pageable);
    }

    @Override
    public List<DemandeRendezVous> listerDemandesPatient(Long patientId) {
        return demandeRepository.findByPatientId(patientId);
    }

    @Override
    public Page<DemandeRendezVous> listerDemandesPatient(Long patientId, Pageable pageable) {
        return demandeRepository.findByPatientId(patientId, pageable);
    }

    @Override
    public DemandeRendezVous findById(Long id) {
        return demandeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Demande de rendez-vous introuvable avec l'id " + id));
    }

    @Override
    public DemandeRendezVous modifierDemande(Long id, DemandeRendezVous demande) {
        DemandeRendezVous existing = findById(id);
        existing.setNumero(demande.getNumero());
        existing.setDate(demande.getDate());
        existing.setHeureDebut(demande.getHeureDebut());
        existing.setHeureFin(demande.getHeureFin());
        existing.setDateDemande(demande.getDateDemande());
        existing.setDescription(demande.getDescription());
        existing.setSpecialite(demande.getSpecialite());
        existing.setPatient(demande.getPatient());
        return demandeRepository.save(existing);
    }

    @Override
    public DemandeRendezVous modifierPartiellement(Long id, DemandeRendezVous demande) {
        DemandeRendezVous existing = findById(id);
        if (demande.getNumero() != null) {
            existing.setNumero(demande.getNumero());
        }
        if (demande.getDate() != null) {
            existing.setDate(demande.getDate());
        }
        if (demande.getHeureDebut() != null) {
            existing.setHeureDebut(demande.getHeureDebut());
        }
        if (demande.getHeureFin() != null) {
            existing.setHeureFin(demande.getHeureFin());
        }
        if (demande.getDateDemande() != null) {
            existing.setDateDemande(demande.getDateDemande());
        }
        if (demande.getDescription() != null) {
            existing.setDescription(demande.getDescription());
        }
        if (demande.getSpecialite() != null) {
            existing.setSpecialite(demande.getSpecialite());
        }
        if (demande.getPatient() != null) {
            existing.setPatient(demande.getPatient());
        }
        return demandeRepository.save(existing);
    }

    @Override
    public boolean supprimerDemande(Long id) {
        if (!demandeRepository.existsById(id)) {
            throw new ResourceNotFoundException("Demande de rendez-vous introuvable avec l'id " + id);
        }
        demandeRepository.deleteById(id);
        return true;
    }
}
