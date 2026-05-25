package ism.l3.spring.mapper;

import org.springframework.stereotype.Component;

import ism.l3.spring.dto.PatientRequest;
import ism.l3.spring.dto.PatientResponse;
import ism.l3.spring.entity.Patient;

@Component
public class PatientMapper {

    private final DateMapper dateMapper;

    public PatientMapper(DateMapper dateMapper) {
        this.dateMapper = dateMapper;
    }

    public Patient toEntity(PatientRequest request) {
        return Patient.builder()
                .nom(request.nom())
                .prenom(request.prenom())
                .telephone(request.telephone())
                .email(request.email())
                .build();
    }

    public PatientResponse toResponse(Patient patient) {
        return new PatientResponse(
                patient.getId(),
                patient.getNom(),
                patient.getPrenom(),
                patient.getTelephone(),
                patient.getEmail(),
                dateMapper.toFrenchDateTime(patient.getDateCreation()));
    }
}
