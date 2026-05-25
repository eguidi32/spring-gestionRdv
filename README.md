# Spring Gestion Rdv

Application Spring Boot de gestion de rendez-vous médicaux.

## Lancement en développement

L'application démarre sur le port `10000`.

```bash
mvn spring-boot:run
```

Liens utiles :

| Outil | URL |
| --- | --- |
| API Spring Boot | `http://localhost:10000/api` |
| Console H2 | `http://localhost:10000/h2-console` |
| Documentation Swagger/OpenAPI | `http://localhost:10000/swagger-ui.html` |

Paramètres H2 :

| Champ | Valeur |
| --- | --- |
| JDBC URL | `jdbc:h2:mem:gestion_rdv` |
| User Name | `sa` |
| Password | laisser vide |

Des données de test sont insérées automatiquement au démarrage avec un `CommandLineRunner`.

## Fake API avec JSON Server

Un fichier de simulation est disponible dans `fake-api/db.json`.

```bash
npx json-server --watch fake-api/db.json --port 3001
```

Ressources simulées :

| Ressource | URL |
| --- | --- |
| Patients | `http://localhost:3001/patients` |
| Demandes de rendez-vous | `http://localhost:3001/demandes-rendez-vous` |

## API REST

Toutes les ressources sont exposées sous le préfixe `/api`.

### Patients

| Méthode | URL | Rôle |
| --- | --- | --- |
| `GET` | `/api/patients` | Lister les patients |
| `GET` | `/api/patients?nom=diop` | Filtrer les patients par nom |
| `GET` | `/api/patients/{id}` | Afficher un patient |
| `POST` | `/api/patients` | Créer un patient |
| `PUT` | `/api/patients/{id}` | Remplacer toutes les informations d'un patient |
| `PATCH` | `/api/patients/{id}` | Modifier une partie des informations d'un patient |
| `DELETE` | `/api/patients/{id}` | Supprimer un patient |
| `GET` | `/api/patients/{id}/demandes-rendez-vous` | Lister les demandes d'un patient |

Exemple de création :

```json
{
  "nom": "Diop",
  "prenom": "Awa",
  "telephone": "771234567",
  "email": "awa.diop@example.com"
}
```

### Demandes de rendez-vous

| Méthode | URL | Rôle |
| --- | --- | --- |
| `GET` | `/api/demandes-rendez-vous` | Lister les demandes |
| `GET` | `/api/demandes-rendez-vous/{id}` | Afficher une demande |
| `POST` | `/api/demandes-rendez-vous` | Créer une demande |
| `PUT` | `/api/demandes-rendez-vous/{id}` | Remplacer toute une demande |
| `PATCH` | `/api/demandes-rendez-vous/{id}` | Modifier une partie d'une demande |
| `DELETE` | `/api/demandes-rendez-vous/{id}` | Supprimer une demande |

Exemple de création :

```json
{
  "dateDemande": "2026-05-23T14:30:00",
  "description": "Consultation de contrôle",
  "specialite": "GENERALISTE",
  "patientId": 1
}
```

Codes de statut utilisés :

| Code | Signification |
| --- | --- |
| `200` | Requête traitée avec succès |
| `201` | Ressource créée |
| `204` | Ressource supprimée, sans contenu retourné |
| `404` | Ressource introuvable |

## Notes de conception

- `@PathVariable` est utilisé pour identifier une ressource dans l'URL, par exemple `/api/patients/1`.
- `@RequestParam` est utilisé pour filtrer une liste, par exemple `/api/patients?nom=diop`.
- Les contrôleurs retournent des `ResponseEntity` pour maîtriser les codes HTTP.
- Les entités ne sont pas exposées directement : les échanges passent par des DTO.
