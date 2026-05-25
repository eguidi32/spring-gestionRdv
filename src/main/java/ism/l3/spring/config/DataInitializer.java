package ism.l3.spring.config;

import java.time.LocalDateTime;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import ism.l3.spring.entity.DemandeRendezVous;
import ism.l3.spring.entity.Patient;
import ism.l3.spring.entity.Specialite;
import ism.l3.spring.service.DemandeService;
import ism.l3.spring.service.PatientService;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initData(PatientService patientService, DemandeService demandeService) {
        return args -> {
            if (!patientService.listerPatients().isEmpty()) {
                return;
            }

            Patient awa = new Patient();
            awa.setNom("Diop");
            awa.setPrenom("Awa");
            awa.setTelephone("771234567");
            awa.setEmail("awa.diop@example.com");
            awa = patientService.creerPatient(awa);

            Patient moussa = new Patient();
            moussa.setNom("Ba");
            moussa.setPrenom("Moussa");
            moussa.setTelephone("781112233");
            moussa.setEmail("moussa.ba@example.com");
            moussa = patientService.creerPatient(moussa);

            Patient fatou = new Patient();
            fatou.setNom("Ndiaye");
            fatou.setPrenom("Fatou");
            fatou.setTelephone("762223344");
            fatou.setEmail("fatou.ndiaye@example.com");
            fatou = patientService.creerPatient(fatou);

            DemandeRendezVous demandeAwa = new DemandeRendezVous();
            demandeAwa.setDateDemande(LocalDateTime.now().plusDays(1).withSecond(0).withNano(0));
            demandeAwa.setDescription("Consultation de contrôle");
            demandeAwa.setSpecialite(Specialite.GENERALISTE);
            demandeAwa.setPatient(awa);
            demandeService.creerDemande(demandeAwa);

            DemandeRendezVous demandeMoussa = new DemandeRendezVous();
            demandeMoussa.setDateDemande(LocalDateTime.now().plusDays(3).withSecond(0).withNano(0));
            demandeMoussa.setDescription("Douleurs thoraciques");
            demandeMoussa.setSpecialite(Specialite.CARDIOLOGIE);
            demandeMoussa.setPatient(moussa);
            demandeService.creerDemande(demandeMoussa);
        };
    }
}
