# Spring Gestion Rdv

Application Spring Boot de gestion de rendez-vous médicaux.

## API REST

Toutes les ressources sont exposées sous le préfixe `/api`.

### Patients

| Méthode | URL | Rôle |
| --- | --- | --- |
| `GET` | `/api/patients` | Lister les patients |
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
