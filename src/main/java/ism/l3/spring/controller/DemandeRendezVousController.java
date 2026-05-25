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

import ism.l3.spring.dto.DemandeRendezVousRequest;
import ism.l3.spring.dto.DemandeRendezVousResponse;
import ism.l3.spring.dto.PageResponse;
import ism.l3.spring.dto.RestResponse;
import ism.l3.spring.entity.DemandeRendezVous;
import ism.l3.spring.entity.Patient;
import ism.l3.spring.mapper.DemandeRendezVousMapper;
import ism.l3.spring.service.DemandeService;
import ism.l3.spring.service.PatientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/demandes-rendez-vous")
@RequiredArgsConstructor
public class DemandeRendezVousController {

    private final DemandeService demandeService;
    private final PatientService patientService;
    private final DemandeRendezVousMapper demandeMapper;

    @GetMapping
    public ResponseEntity<RestResponse<PageResponse<DemandeRendezVousResponse>>> listerDemandes(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {
        Page<DemandeRendezVousResponse> demandes = demandeService.listerDemandes(PageRequest.of(page, size))
                .map(demandeMapper::toResponse);
        return ResponseEntity.ok(RestResponse.success(
                HttpStatus.OK.value(),
                "Demandes de rendez-vous récupérées avec succès",
                PageResponse.from(demandes)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<RestResponse<DemandeRendezVousResponse>> trouverDemande(@PathVariable Long id) {
        DemandeRendezVous demande = demandeService.findById(id);
        return ResponseEntity.ok(RestResponse.success(
                HttpStatus.OK.value(),
                "Demande de rendez-vous récupérée avec succès",
                demandeMapper.toResponse(demande)));
    }

    @PostMapping
    public ResponseEntity<RestResponse<DemandeRendezVousResponse>> creerDemande(
            @Valid @RequestBody DemandeRendezVousRequest request) {
        Patient patient = patientService.findById(request.patientId());
        DemandeRendezVous saved = demandeService.creerDemande(demandeMapper.toEntity(request, patient));
        return ResponseEntity.status(HttpStatus.CREATED).body(RestResponse.success(
                HttpStatus.CREATED.value(),
                "Demande de rendez-vous créée avec succès",
                demandeMapper.toResponse(saved)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<RestResponse<DemandeRendezVousResponse>> modifierDemande(@PathVariable Long id,
            @Valid @RequestBody DemandeRendezVousRequest request) {
        Patient patient = patientService.findById(request.patientId());
        DemandeRendezVous demande = demandeService.modifierDemande(id, demandeMapper.toEntity(request, patient));
        return ResponseEntity.ok(RestResponse.success(
                HttpStatus.OK.value(),
                "Demande de rendez-vous modifiée avec succès",
                demandeMapper.toResponse(demande)));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<RestResponse<DemandeRendezVousResponse>> modifierPartiellement(@PathVariable Long id,
            @RequestBody DemandeRendezVousRequest request) {
        Patient patient = request.patientId() == null ? null : patientService.findById(request.patientId());
        DemandeRendezVous demande = demandeService.modifierPartiellement(id, demandeMapper.toEntity(request, patient));
        return ResponseEntity.ok(RestResponse.success(
                HttpStatus.OK.value(),
                "Demande de rendez-vous modifiée partiellement avec succès",
                demandeMapper.toResponse(demande)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<RestResponse<Void>> supprimerDemande(@PathVariable Long id) {
        demandeService.supprimerDemande(id);
        return ResponseEntity.ok(RestResponse.success(
                HttpStatus.OK.value(),
                "Demande de rendez-vous supprimée avec succès",
                null));
    }
}
