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
| API Spring Boot | `http://localhost:10000/api/v1` |
| Console H2 | `http://localhost:10000/h2-console` |
| Documentation Swagger/OpenAPI | `http://localhost:10000/swagger-ui.html` |

Paramètres H2 :

| Champ | Valeur |
| --- | --- |
| JDBC URL | `jdbc:h2:mem:gestion_rdv` |
| User Name | `sa` |
| Password | laisser vide |

Des données de test sont insérées automatiquement au démarrage avec des fixtures `CommandLineRunner` ordonnées.

## Sécurité JWT

Les routes `/api/v1/patients/**` et `/api/v1/demandes-rendez-vous/**` sont protégées par un token JWT.
Les routes d'authentification, Swagger et H2 restent publiques.
Les lectures (`GET`) sont accessibles aux rôles `USER` et `ADMIN`, tandis que les créations, modifications et suppressions sont réservées au rôle `ADMIN`.

Comptes de test :

| Login | Mot de passe | Rôle |
| --- | --- | --- |
| `admin` | `admin123` | `ADMIN` |
| `user` | `user123` | `USER` |

Connexion :

```http
POST /api/v1/auth/login
Content-Type: application/json
```

```json
{
  "username": "admin",
  "password": "admin123"
}
```

Utilisation du token :

```http
Authorization: Bearer <token>
```

Déconnexion :

```http
POST /api/v1/auth/logout
Authorization: Bearer <token>
```

La clé JWT est configurable avec la variable d'environnement `JWT_SECRET`.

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

Toutes les ressources sont exposées sous le préfixe `/api/v1`.

### Patients

| Méthode | URL | Rôle |
| --- | --- | --- |
| `GET` | `/api/v1/patients` | Lister les patients |
| `GET` | `/api/v1/patients?nom=diop` | Filtrer les patients par nom |
| `GET` | `/api/v1/patients?page=0&size=3` | Paginer les patients |
| `GET` | `/api/v1/patients/{id}` | Afficher un patient |
| `POST` | `/api/v1/patients` | Créer un patient |
| `PUT` | `/api/v1/patients/{id}` | Remplacer toutes les informations d'un patient |
| `PATCH` | `/api/v1/patients/{id}` | Modifier une partie des informations d'un patient |
| `DELETE` | `/api/v1/patients/{id}` | Supprimer un patient |
| `GET` | `/api/v1/patients/{id}/demandes-rendez-vous` | Lister les demandes d'un patient |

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
| `GET` | `/api/v1/demandes-rendez-vous` | Lister les demandes |
| `GET` | `/api/v1/demandes-rendez-vous?page=0&size=3` | Paginer les demandes |
| `GET` | `/api/v1/demandes-rendez-vous/{id}` | Afficher une demande |
| `POST` | `/api/v1/demandes-rendez-vous` | Créer une demande |
| `PUT` | `/api/v1/demandes-rendez-vous/{id}` | Remplacer toute une demande |
| `PATCH` | `/api/v1/demandes-rendez-vous/{id}` | Modifier une partie d'une demande |
| `DELETE` | `/api/v1/demandes-rendez-vous/{id}` | Supprimer une demande |

Exemple de création :

```json
{
  "numero": "DRV-003",
  "date": "2026-05-28",
  "heureDebut": "09:00:00",
  "heureFin": "09:30:00",
  "dateDemande": "2026-05-28T09:00:00",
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
| `400` | Requête invalide ou données non valides |
| `401` | Non authentifié ou identifiants invalides |
| `403` | Authentifié mais accès interdit |
| `404` | Ressource introuvable |
| `500` | Erreur interne du serveur |

## Format de réponse standard

Toutes les routes retournent une réponse structurée avec les mêmes clés.

```json
{
  "success": true,
  "status": 200,
  "message": "Patients récupérés avec succès",
  "data": {
    "content": [],
    "page": 0,
    "size": 5,
    "totalElements": 0,
    "totalPages": 0,
    "first": true,
    "last": true
  },
  "timestamp": "2026-05-25T02:30:00"
}
```

## Notes de conception

- `@PathVariable` est utilisé pour identifier une ressource dans l'URL, par exemple `/api/v1/patients/1`.
- `@RequestParam` est utilisé pour filtrer ou paginer une liste, par exemple `/api/v1/patients?nom=diop&page=0&size=3`.
- Les contrôleurs retournent des `ResponseEntity` pour maîtriser les codes HTTP.
- Les entités ne sont pas exposées directement : les échanges passent par des DTO.
- Les DTO d'entrée sont validés avant le traitement métier.
- Les DTO sont des `record` Java immutables.
- Les erreurs sont centralisées dans un `GlobalExceptionHandler`.
- Spring Security protège les ressources avec une configuration stateless et un JWT envoyé dans le header `Authorization`.
- Les données de test sont chargées par des fixtures ordonnées avec `@Order`.

Exemple de réponse d'erreur :

```json
{
  "success": false,
  "status": 400,
  "message": "La requête contient des données invalides",
  "data": {
    "email": "L'email est invalide"
  },
  "timestamp": "2026-05-25T02:30:00"
}
```
