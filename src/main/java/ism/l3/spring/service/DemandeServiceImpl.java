package ism.l3.spring.service;

import java.util.List;

import org.springframework.stereotype.Service;

import ism.l3.spring.entity.DemandeRendezVous;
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
}
