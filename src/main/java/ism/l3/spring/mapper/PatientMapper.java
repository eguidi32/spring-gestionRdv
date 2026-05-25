package ism.l3.spring.mapper;

import org.springframework.stereotype.Component;

import ism.l3.spring.dto.PatientRequest;
import ism.l3.spring.dto.PatientResponse;
import ism.l3.spring.entity.Patient;

@Component
public class PatientMapper {

    public Patient toEntity(PatientRequest request) {
        Patient patient = new Patient();
        patient.setNom(request.getNom());
        patient.setPrenom(request.getPrenom());
        patient.setTelephone(request.getTelephone());
        patient.setEmail(request.getEmail());
        return patient;
    }

    public PatientResponse toResponse(Patient patient) {
        return new PatientResponse(
                patient.getId(),
                patient.getNom(),
                patient.getPrenom(),
                patient.getTelephone(),
                patient.getEmail(),
                patient.getDateCreation());
    }
}
