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
    public Patient findById(Long id) {
        return patientRepository.findById(id).orElse(null);
    }
}
