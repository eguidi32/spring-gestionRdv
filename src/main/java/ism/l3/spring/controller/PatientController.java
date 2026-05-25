package ism.l3.spring.controller;

import java.util.List;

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
import ism.l3.spring.dto.PatientRequest;
import ism.l3.spring.dto.PatientResponse;
import ism.l3.spring.entity.Patient;
import ism.l3.spring.mapper.DemandeRendezVousMapper;
import ism.l3.spring.mapper.PatientMapper;
import ism.l3.spring.service.DemandeService;
import ism.l3.spring.service.PatientService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/patients")
@RequiredArgsConstructor
public class PatientController {

    private final PatientService patientService;
    private final DemandeService demandeService;
    private final PatientMapper patientMapper;
    private final DemandeRendezVousMapper demandeMapper;

    @GetMapping
    public ResponseEntity<List<PatientResponse>> listerPatients(@RequestParam(required = false) String nom) {
        List<PatientResponse> patients = patientService.rechercherParNom(nom).stream()
                .map(patientMapper::toResponse)
                .toList();
        return ResponseEntity.ok(patients);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PatientResponse> trouverPatient(@PathVariable Long id) {
        Patient patient = patientService.findById(id);
        if (patient == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(patientMapper.toResponse(patient));
    }

    @PostMapping
    public ResponseEntity<PatientResponse> creerPatient(@RequestBody PatientRequest request) {
        Patient saved = patientService.creerPatient(patientMapper.toEntity(request));
        return ResponseEntity.status(HttpStatus.CREATED).body(patientMapper.toResponse(saved));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PatientResponse> modifierPatient(@PathVariable Long id, @RequestBody PatientRequest request) {
        Patient patient = patientService.modifierPatient(id, patientMapper.toEntity(request));
        if (patient == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(patientMapper.toResponse(patient));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<PatientResponse> modifierPartiellement(@PathVariable Long id,
            @RequestBody PatientRequest request) {
        Patient patient = patientService.modifierPartiellement(id, patientMapper.toEntity(request));
        if (patient == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(patientMapper.toResponse(patient));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimerPatient(@PathVariable Long id) {
        if (!patientService.supprimerPatient(id)) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/demandes-rendez-vous")
    public ResponseEntity<List<DemandeRendezVousResponse>> listerDemandesPatient(@PathVariable Long id) {
        if (patientService.findById(id) == null) {
            return ResponseEntity.notFound().build();
        }
        List<DemandeRendezVousResponse> demandes = demandeService.listerDemandesPatient(id).stream()
                .map(demandeMapper::toResponse)
                .toList();
        return ResponseEntity.ok(demandes);
    }
}
