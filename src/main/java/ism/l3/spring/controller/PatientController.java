package ism.l3.spring.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import ism.l3.spring.dto.DemandeRendezVousResponse;
import ism.l3.spring.dto.PageResponse;
import ism.l3.spring.dto.PatientRequest;
import ism.l3.spring.dto.PatientResponse;
import ism.l3.spring.dto.RestResponse;
import ism.l3.spring.entity.Patient;
import ism.l3.spring.mapper.DemandeRendezVousMapper;
import ism.l3.spring.mapper.PatientMapper;
import ism.l3.spring.service.DemandeService;
import ism.l3.spring.service.PatientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/patients")
@RequiredArgsConstructor
public class PatientController {

    private final PatientService patientService;
    private final DemandeService demandeService;
    private final PatientMapper patientMapper;
    private final DemandeRendezVousMapper demandeMapper;

    @GetMapping
    public ResponseEntity<RestResponse<PageResponse<PatientResponse>>> listerPatients(
            @RequestParam(required = false) String nom,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {
        Page<PatientResponse> patients = patientService.rechercherParNom(nom, PageRequest.of(page, size))
                .map(patientMapper::toResponse);
        return ResponseEntity.ok(RestResponse.success(
                HttpStatus.OK.value(),
                "Patients récupérés avec succès",
                PageResponse.from(patients)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<RestResponse<PatientResponse>> trouverPatient(@PathVariable Long id) {
        Patient patient = patientService.findById(id);
        return ResponseEntity.ok(RestResponse.success(
                HttpStatus.OK.value(),
                "Patient récupéré avec succès",
                patientMapper.toResponse(patient)));
    }

    @PostMapping
    public ResponseEntity<RestResponse<PatientResponse>> creerPatient(@Valid @RequestBody PatientRequest request) {
        Patient saved = patientService.creerPatient(patientMapper.toEntity(request));
        return ResponseEntity.status(HttpStatus.CREATED).body(RestResponse.success(
                HttpStatus.CREATED.value(),
                "Patient créé avec succès",
                patientMapper.toResponse(saved)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<RestResponse<PatientResponse>> modifierPatient(@PathVariable Long id,
            @Valid @RequestBody PatientRequest request) {
        Patient patient = patientService.modifierPatient(id, patientMapper.toEntity(request));
        return ResponseEntity.ok(RestResponse.success(
                HttpStatus.OK.value(),
                "Patient modifié avec succès",
                patientMapper.toResponse(patient)));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<RestResponse<PatientResponse>> modifierPartiellement(@PathVariable Long id,
            @RequestBody PatientRequest request) {
        Patient patient = patientService.modifierPartiellement(id, patientMapper.toEntity(request));
        return ResponseEntity.ok(RestResponse.success(
                HttpStatus.OK.value(),
                "Patient modifié partiellement avec succès",
                patientMapper.toResponse(patient)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<RestResponse<Void>> supprimerPatient(@PathVariable Long id) {
        patientService.supprimerPatient(id);
        return ResponseEntity.ok(RestResponse.success(
                HttpStatus.OK.value(),
                "Patient supprimé avec succès",
                null));
    }

    @GetMapping("/{id}/demandes-rendez-vous")
    public ResponseEntity<RestResponse<PageResponse<DemandeRendezVousResponse>>> listerDemandesPatient(
            @PathVariable Long id,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {
        patientService.findById(id);
        Page<DemandeRendezVousResponse> demandes = demandeService.listerDemandesPatient(id, PageRequest.of(page, size))
                .map(demandeMapper::toResponse);
        return ResponseEntity.ok(RestResponse.success(
                HttpStatus.OK.value(),
                "Demandes du patient récupérées avec succès",
                PageResponse.from(demandes)));
    }
}
