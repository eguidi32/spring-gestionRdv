package ism.l3.spring.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import ism.l3.spring.entity.Patient;
import ism.l3.spring.exception.ResourceNotFoundException;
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
    public Page<Patient> listerPatients(Pageable pageable) {
        return patientRepository.findAll(pageable);
    }

    @Override
    public List<Patient> rechercherParNom(String nom) {
        if (nom == null || nom.isBlank()) {
            return listerPatients();
        }
        return patientRepository.rechercherParNom(nom.trim());
    }

    @Override
    public Page<Patient> rechercherParNom(String nom, Pageable pageable) {
        if (nom == null || nom.isBlank()) {
            return listerPatients(pageable);
        }
        return patientRepository.rechercherParNom(nom.trim(), pageable);
    }

    @Override
    public Patient findById(Long id) {
        return patientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Patient introuvable avec l'id " + id));
    }

    @Override
    public Patient modifierPatient(Long id, Patient patient) {
        Patient existing = findById(id);
        existing.setNom(patient.getNom());
        existing.setPrenom(patient.getPrenom());
        existing.setTelephone(patient.getTelephone());
        existing.setEmail(patient.getEmail());
        return patientRepository.save(existing);
    }

    @Override
    public Patient modifierPartiellement(Long id, Patient patient) {
        Patient existing = findById(id);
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
            throw new ResourceNotFoundException("Patient introuvable avec l'id " + id);
        }
        patientRepository.deleteById(id);
        return true;
    }
}
