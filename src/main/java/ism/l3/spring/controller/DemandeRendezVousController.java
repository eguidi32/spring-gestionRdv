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
import org.springframework.web.bind.annotation.RestController;

import ism.l3.spring.dto.DemandeRendezVousRequest;
import ism.l3.spring.dto.DemandeRendezVousResponse;
import ism.l3.spring.entity.DemandeRendezVous;
import ism.l3.spring.entity.Patient;
import ism.l3.spring.mapper.DemandeRendezVousMapper;
import ism.l3.spring.service.DemandeService;
import ism.l3.spring.service.PatientService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/demandes-rendez-vous")
@RequiredArgsConstructor
public class DemandeRendezVousController {

    private final DemandeService demandeService;
    private final PatientService patientService;
    private final DemandeRendezVousMapper demandeMapper;

    @GetMapping
    public ResponseEntity<List<DemandeRendezVousResponse>> listerDemandes() {
        List<DemandeRendezVousResponse> demandes = demandeService.listerDemandes().stream()
                .map(demandeMapper::toResponse)
                .toList();
        return ResponseEntity.ok(demandes);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DemandeRendezVousResponse> trouverDemande(@PathVariable Long id) {
        DemandeRendezVous demande = demandeService.findById(id);
        if (demande == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(demandeMapper.toResponse(demande));
    }

    @PostMapping
    public ResponseEntity<DemandeRendezVousResponse> creerDemande(@RequestBody DemandeRendezVousRequest request) {
        Patient patient = patientService.findById(request.getPatientId());
        if (patient == null) {
            return ResponseEntity.notFound().build();
        }
        DemandeRendezVous saved = demandeService.creerDemande(demandeMapper.toEntity(request, patient));
        return ResponseEntity.status(HttpStatus.CREATED).body(demandeMapper.toResponse(saved));
    }

    @PutMapping("/{id}")
    public ResponseEntity<DemandeRendezVousResponse> modifierDemande(@PathVariable Long id,
            @RequestBody DemandeRendezVousRequest request) {
        Patient patient = patientService.findById(request.getPatientId());
        if (patient == null) {
            return ResponseEntity.notFound().build();
        }
        DemandeRendezVous demande = demandeService.modifierDemande(id, demandeMapper.toEntity(request, patient));
        if (demande == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(demandeMapper.toResponse(demande));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<DemandeRendezVousResponse> modifierPartiellement(@PathVariable Long id,
            @RequestBody DemandeRendezVousRequest request) {
        Patient patient = request.getPatientId() == null ? null : patientService.findById(request.getPatientId());
        if (request.getPatientId() != null && patient == null) {
            return ResponseEntity.notFound().build();
        }
        DemandeRendezVous demande = demandeService.modifierPartiellement(id, demandeMapper.toEntity(request, patient));
        if (demande == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(demandeMapper.toResponse(demande));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimerDemande(@PathVariable Long id) {
        if (!demandeService.supprimerDemande(id)) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}
