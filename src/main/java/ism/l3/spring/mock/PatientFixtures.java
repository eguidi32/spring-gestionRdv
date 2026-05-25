package ism.l3.spring.mock;

import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import ism.l3.spring.entity.Patient;
import ism.l3.spring.service.PatientService;
import lombok.RequiredArgsConstructor;

@Component
@Order(1)
@RequiredArgsConstructor
public class PatientFixtures implements CommandLineRunner {

    private final PatientService patientService;

    @Override
    public void run(String... args) {
        if (!patientService.listerPatients().isEmpty()) {
            return;
        }

        patientService.creerPatient(Patient.builder()
                .nom("Diop")
                .prenom("Awa")
                .telephone("771234567")
                .email("awa.diop@example.com")
                .build());

        patientService.creerPatient(Patient.builder()
                .nom("Ba")
                .prenom("Moussa")
                .telephone("781112233")
                .email("moussa.ba@example.com")
                .build());

        patientService.creerPatient(Patient.builder()
                .nom("Ndiaye")
                .prenom("Fatou")
                .telephone("762223344")
                .email("fatou.ndiaye@example.com")
                .build());
    }
}
