package ism.l3.spring.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import ism.l3.springbootrdv.entity.DemandeRendezVous;

public interface DemandeRepository extends JpaRepository<DemandeRendezVous, Long> {
}
