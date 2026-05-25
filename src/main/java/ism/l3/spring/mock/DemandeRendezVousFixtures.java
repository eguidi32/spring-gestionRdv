package ism.l3.spring.mock;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import ism.l3.spring.entity.DemandeRendezVous;
import ism.l3.spring.entity.Patient;
import ism.l3.spring.entity.Specialite;
import ism.l3.spring.service.DemandeService;
import ism.l3.spring.service.PatientService;
import lombok.RequiredArgsConstructor;

@Component
@Order(2)
@RequiredArgsConstructor
public class DemandeRendezVousFixtures implements CommandLineRunner {

    private final PatientService patientService;
    private final DemandeService demandeService;

    @Override
    public void run(String... args) {
        if (!demandeService.listerDemandes().isEmpty()) {
            return;
        }

        List<Patient> patients = patientService.listerPatients();
        if (patients.size() < 2) {
            return;
        }

        LocalDate demain = LocalDate.now().plusDays(1);
        LocalDate dansTroisJours = LocalDate.now().plusDays(3);

        demandeService.creerDemande(DemandeRendezVous.builder()
                .numero("DRV-001")
                .date(demain)
                .heureDebut(LocalTime.of(14, 30))
                .heureFin(LocalTime.of(15, 0))
                .dateDemande(LocalDateTime.of(demain, LocalTime.of(14, 30)))
                .description("Consultation de contrôle")
                .specialite(Specialite.GENERALISTE)
                .patient(patients.get(0))
                .build());

        demandeService.creerDemande(DemandeRendezVous.builder()
                .numero("DRV-002")
                .date(dansTroisJours)
                .heureDebut(LocalTime.of(10, 0))
                .heureFin(LocalTime.of(10, 45))
                .dateDemande(LocalDateTime.of(dansTroisJours, LocalTime.of(10, 0)))
                .description("Douleurs thoraciques")
                .specialite(Specialite.CARDIOLOGIE)
                .patient(patients.get(1))
                .build());
    }
}
