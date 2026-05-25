package ism.l3.spring.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import ism.l3.spring.entity.Patient;

public interface PatientService {
    Patient creerPatient(Patient patient);
    List<Patient> listerPatients();
    Page<Patient> listerPatients(Pageable pageable);
    List<Patient> rechercherParNom(String nom);
    Page<Patient> rechercherParNom(String nom, Pageable pageable);
    Patient findById(Long id);
    Patient modifierPatient(Long id, Patient patient);
    Patient modifierPartiellement(Long id, Patient patient);
    boolean supprimerPatient(Long id);
}
