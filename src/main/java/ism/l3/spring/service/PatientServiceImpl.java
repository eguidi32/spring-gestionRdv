package ism.l3.spring.service;

import java.util.List;

import org.springframework.stereotype.Service;

import ism.l3.spring.entity.Patient;
import ism.l3.spring.repository.PatientRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PatientServiceImpl implements PatientService {

    private final PatientRepository patientRepository;

    @Override
    public Patient creerPatient(Patient patient) {
        return patientRepository.save(patient);
    }

    @Override
    public List<Patient> listerPatients() {
        return patientRepository.findAll();
    }

    @Override
    public List<Patient> rechercherParNom(String nom) {
        if (nom == null || nom.isBlank()) {
            return listerPatients();
        }
        return patientRepository.rechercherParNom(nom.trim());
    }

    @Override
    public Patient findById(Long id) {
        return patientRepository.findById(id).orElse(null);
    }

    @Override
    public Patient modifierPatient(Long id, Patient patient) {
        Patient existing = findById(id);
        if (existing == null) {
            return null;
        }
        existing.setNom(patient.getNom());
        existing.setPrenom(patient.getPrenom());
        existing.setTelephone(patient.getTelephone());
        existing.setEmail(patient.getEmail());
        return patientRepository.save(existing);
    }

    @Override
    public Patient modifierPartiellement(Long id, Patient patient) {
        Patient existing = findById(id);
        if (existing == null) {
            return null;
        }
        if (patient.getNom() != null) {
            existing.setNom(patient.getNom());
        }
        if (patient.getPrenom() != null) {
            existing.setPrenom(patient.getPrenom());
        }
        if (patient.getTelephone() != null) {
            existing.setTelephone(patient.getTelephone());
        }
        if (patient.getEmail() != null) {
            existing.setEmail(patient.getEmail());
        }
        return patientRepository.save(existing);
    }

    @Override
    public boolean supprimerPatient(Long id) {
        if (!patientRepository.existsById(id)) {
            return false;
        }
        patientRepository.deleteById(id);
        return true;
    }
}
