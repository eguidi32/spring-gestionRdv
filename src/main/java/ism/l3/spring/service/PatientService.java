package ism.l3.spring.service;

import java.util.List;

import ism.l3.spring.entity.Patient;

public interface PatientService {
    Patient creerPatient(Patient patient);
    List<Patient> listerPatients();
    List<Patient> rechercherParNom(String nom);
    Patient findById(Long id);
    Patient modifierPatient(Long id, Patient patient);
    Patient modifierPartiellement(Long id, Patient patient);
    boolean supprimerPatient(Long id);
}
