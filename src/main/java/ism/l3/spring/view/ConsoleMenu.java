package ism.l3.spring.view;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Scanner;

import org.springframework.stereotype.Component;

import ism.l3.spring.entity.DemandeRendezVous;
import ism.l3.spring.entity.Patient;
import ism.l3.spring.entity.Specialite;
import ism.l3.spring.exception.ResourceNotFoundException;
import ism.l3.spring.service.DemandeService;
import ism.l3.spring.service.PatientService;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class ConsoleMenu {

    private final PatientService patientService;
    private final DemandeService demandeService;

    public void start() {
        try (Scanner sc = new Scanner(System.in)) {
            int choix = 0;
            while (choix != 5) {
                afficherMenu();
                try {
                    choix = Integer.parseInt(sc.nextLine().trim());
                } catch (Exception e) {
                    System.out.println("Choix invalide");
                    continue;
                }

                switch (choix) {
                    case 1 -> ajouterPatient(sc);
                    case 2 -> listerPatients();
                    case 3 -> ajouterDemande(sc);
                    case 4 -> listerDemandes();
                    case 5 -> System.out.println("Au revoir");
                    default -> System.out.println("Option non reconnue");
                }
            }
        }
    }

    private void afficherMenu() {
        System.out.println("\n--- Menu Spring Boot ---");
        System.out.println("1 - Ajouter un patient");
        System.out.println("2 - Lister les patients");
        System.out.println("3 - Ajouter une demande de rendez-vous");
        System.out.println("4 - Lister les demandes");
        System.out.println("5 - Quitter");
        System.out.print("Choix: ");
    }

    private void ajouterPatient(Scanner sc) {
        System.out.println("--- Nouveau patient ---");
        System.out.print("Nom: ");
        String nom = sc.nextLine().trim();
        System.out.print("Prénom: ");
        String prenom = sc.nextLine().trim();
        System.out.print("Téléphone: ");
        String telephone = sc.nextLine().trim();
        System.out.print("Email: ");
        String email = sc.nextLine().trim();

        Patient p = new Patient();
        p.setNom(nom);
        p.setPrenom(prenom);
        p.setTelephone(telephone);
        p.setEmail(email);

        Patient saved = patientService.creerPatient(p);
        System.out.println("Patient créé avec id=" + saved.getId());
    }

    private void listerPatients() {
        List<Patient> patients = patientService.listerPatients();
        System.out.println("--- Liste des patients ---");
        patients.forEach(p -> System.out.println(p.getId() + " - " + p.getNom() + " " + p.getPrenom()));
    }

    private void ajouterDemande(Scanner sc) {
        System.out.println("--- Nouvelle demande ---");
        System.out.print("ID patient: ");
        Long patientId = Long.parseLong(sc.nextLine().trim());
        Patient patient;
        try {
            patient = patientService.findById(patientId);
        } catch (ResourceNotFoundException e) {
            System.out.println("Patient introuvable");
            return;
        }

        System.out.print("Date et heure (YYYY-MM-DDTHH:MM), ex: 2026-05-21T14:30: ");
        LocalDateTime date = LocalDateTime.parse(sc.nextLine().trim());

        System.out.print("Description: ");
        String description = sc.nextLine().trim();

        Specialite[] values = Specialite.values();
        for (int i = 0; i < values.length; i++) {
            System.out.println((i + 1) + " - " + values[i]);
        }
        System.out.print("Spécialité (numéro): ");
        int idx = Integer.parseInt(sc.nextLine().trim()) - 1;
        if (idx < 0 || idx >= values.length) {
            System.out.println("Spécialité invalide");
            return;
        }

        DemandeRendezVous d = new DemandeRendezVous();
        d.setDateDemande(date);
        d.setDescription(description);
        d.setSpecialite(values[idx]);
        d.setPatient(patient);

        DemandeRendezVous saved = demandeService.creerDemande(d);
        System.out.println("Demande créée avec id=" + saved.getId());
    }

    private void listerDemandes() {
        List<DemandeRendezVous> demandes = demandeService.listerDemandes();
        System.out.println("--- Liste des demandes ---");
        demandes.forEach(d -> System.out.println(
                d.getId() + " - " + d.getDateDemande() + " - " + d.getSpecialite() + " - patientId="
                        + (d.getPatient() != null ? d.getPatient().getId() : "null")));
    }
}
