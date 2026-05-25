package ism.l3.spring.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import ism.l3.spring.entity.DemandeRendezVous;

public interface DemandeRepository extends JpaRepository<DemandeRendezVous, Long> {
    List<DemandeRendezVous> findByPatientId(Long patientId);
    Page<DemandeRendezVous> findByPatientId(Long patientId, Pageable pageable);
}
