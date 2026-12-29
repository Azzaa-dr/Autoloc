# 🧪 TESTS POSTMAN - ATELIER 7 + PARTIE 5

**Base URL:** `http://localhost:9090/api`

---

## ✅ TEST 1: Créer Agence VALIDE (201 Created + DTO)

```
POST http://localhost:9090/api/agences
Content-Type: application/json

{
  "nom": "Agence Tunis Centre",
  "ville": "Tunis",
  "adresse": "123 Rue de la République",
  "telephone": "71234567"
}
```

**Résultat attendu:**
- Status: **201 Created**
- Response: `AgenceDTO` avec tous les champs

---

## ❌ TEST 2: Créer Agence SANS NOM (validation Bean échoue)

```
POST http://localhost:9090/api/agences
Content-Type: application/json

{
  "ville": "Tunis",
  "adresse": "123 Rue",
  "telephone": "71234567"
}
```

**Résultat attendu:**
- Status: **400 Bad Request**
- Error: "Le nom de l'agence est obligatoire"

---

## ✅ TEST 3: Créer Client VALIDE (201 Created + DTO)

```
POST http://localhost:9090/api/clients
Content-Type: application/json

{
  "nom": "Dupont",
  "prenom": "Jean",
  "email": "jean.dupont@gmail.com",
  "numTelephone": "98765432",
  "numPermis": "ABC123456",
  "adresse": "45 Avenue Mohamed Ali"
}
```

**Résultat attendu:**
- Status: **201 Created**
- Response: `ClientDTO` avec tous les champs

---

## ❌ TEST 4: Créer Client EMAIL INVALIDE (validation Bean échoue)

```
POST http://localhost:9090/api/clients
Content-Type: application/json

{
  "nom": "Dupont",
  "prenom": "Jean",
  "email": "invalid-email-format",
  "numTelephone": "98765432",
  "numPermis": "ABC123456",
  "adresse": "45 Avenue Mohamed Ali"
}
```

**Résultat attendu:**
- Status: **400 Bad Request**
- Error: "Format email invalide"

---

## ❌ TEST 5: Créer Client SANS EMAIL (validation Bean échoue)

```
POST http://localhost:9090/api/clients
Content-Type: application/json

{
  "nom": "Dupont",
  "prenom": "Jean",
  "numTelephone": "98765432",
  "numPermis": "ABC123456",
  "adresse": "45 Avenue Mohamed Ali"
}
```

**Résultat attendu:**
- Status: **400 Bad Request**
- Error: "L'email est obligatoire"

---

## ✅ TEST 6: Récupérer Agences (200 OK + Array de DTO)

```
GET http://localhost:9090/api/agences
```

**Résultat attendu:**
- Status: **200 OK**
- Response: Array de `AgenceDTO`

---

## ✅ TEST 7: Récupérer Clients (200 OK + Array de DTO)

```
GET http://localhost:9090/api/clients
```

**Résultat attendu:**
- Status: **200 OK**
- Response: Array de `ClientDTO`

---

## ✅ TEST 8: Créer Paiement VALIDE (201 Created + PaiementDTO)

```
POST http://localhost:9090/api/paiements
Content-Type: application/json

{
  "montant": 150.50,
  "datePaiement": "2024-11-25",
  "modePaiement": "CARTE",
  "contratId": 1
}
```

**Résultat attendu:**
- Status: **201 Created**
- Response: `PaiementDTO` avec tous les champs
```json
{
  "idPaiement": 1,
  "montant": 150.50,
  "datePaiement": "2024-11-25",
  "modePaiement": "CARTE",
  "contratId": 1
}
```

---

## ❌ TEST 9: Créer Paiement MONTANT NÉGATIF (validation Bean échoue)

```
POST http://localhost:9090/api/paiements
Content-Type: application/json

{
  "montant": -50.00,
  "datePaiement": "2024-11-25",
  "modePaiement": "CARTE",
  "contratId": 1
}
```

**Résultat attendu:**
- Status: **400 Bad Request**
- Error: "Le montant doit être positif"

---

## ❌ TEST 10: Créer Paiement SANS MODE PAIEMENT (validation Bean échoue)

```
POST http://localhost:9090/api/paiements
Content-Type: application/json

{
  "montant": 150.50,
  "datePaiement": "2024-11-25",
  "contratId": 1
}
```

**Résultat attendu:**
- Status: **400 Bad Request**
- Error: "Le mode de paiement est obligatoire"

---

## ❌ TEST 11: Créer Paiement CONTRAT INTROUVABLE (404 Not Found)

```
POST http://localhost:9090/api/paiements
Content-Type: application/json

{
  "montant": 150.50,
  "datePaiement": "2024-11-25",
  "modePaiement": "CARTE",
  "contratId": 99999
}
```

**Résultat attendu:**
- Status: **400 Bad Request** (ou **404 Not Found**)
- Error: "Contrat avec l'id 99999 introuvable"

---

## 📸 COMMENT CAPTURER:

1. **Ouvre Postman**
2. **Pour chaque test:**
   - Colle l'URL et le JSON dans le Body (raw, JSON)
   - Clique **Send**
   - Fais une **capture d'écran** montrant:
     - L'URL
     - Le Body (request)
     - Le Status Code (en haut)
     - La Response (body)
   - Nomme: `TEST_1_Agence_Valide.png`, `TEST_2_Agence_SansNom.png`, etc.

3. **Crée un dossier** `captures_validation` dans le projet

---

## ✅ TEST 12: Modifier Agence VALIDE (200 OK + AgenceDTO)

```
PUT http://localhost:9090/api/agences/1
Content-Type: application/json

{
  "nom": "Agence Tunis Centre Modifiée",
  "ville": "Sfax",
  "adresse": "456 Rue de la Paix",
  "telephone": "74567890"
}
```

**Résultat attendu:**
- Status: **200 OK**
- Response: `AgenceDTO` modifiée
```json
{
  "idAgence": 1,
  "nom": "Agence Tunis Centre Modifiée",
  "ville": "Sfax",
  "adresse": "456 Rue de la Paix",
  "telephone": "74567890",
  "employeIds": [],
  "vehiculeIds": []
}
```

---

## ❌ TEST 13: Modifier Agence SANS NOM (validation échoue - 400)

```
PUT http://localhost:9090/api/agences/1
Content-Type: application/json

{
  "ville": "Tunis",
  "adresse": "123 Rue",
  "telephone": "71234567"
}
```

**Résultat attendu:**
- Status: **400 Bad Request**
- Error: "Le nom est obligatoire"

---

## ❌ TEST 14: Modifier Agence SANS VILLE (validation échoue - 400)

```
PUT http://localhost:9090/api/agences/1
Content-Type: application/json

{
  "nom": "Agence Test",
  "adresse": "123 Rue",
  "telephone": "71234567"
}
```

**Résultat attendu:**
- Status: **400 Bad Request**
- Error: "La ville est obligatoire"

---

## ❌ TEST 15: Modifier Agence INTROUVABLE (404)

```
PUT http://localhost:9090/api/agences/99999
Content-Type: application/json

{
  "nom": "Agence Test",
  "ville": "Tunis",
  "adresse": "123 Rue",
  "telephone": "71234567"
}
```

**Résultat attendu:**
- Status: **404 Not Found**
- Error: "Agence avec l'id 99999 introuvable"

---

## ✅ TEST 16: Modifier Réservation VALIDE (200 OK + ReservationResponseDTO)

```
PUT http://localhost:9090/api/reservations/1
Content-Type: application/json

{
  "dateDebut": "2024-12-01",
  "dateFin": "2024-12-05",
  "statut": "CONFIRMEE",
  "clientId": 1,
  "vehiculeId": 1
}
```

**Résultat attendu:**
- Status: **200 OK**
- Response: `ReservationResponseDTO` modifiée avec tous les champs

---

## ❌ TEST 17: Modifier Réservation - DATE PASSÉE (validation échoue - 400)

```
PUT http://localhost:9090/api/reservations/1
Content-Type: application/json

{
  "dateDebut": "2024-11-20",
  "dateFin": "2024-11-25",
  "statut": "CONFIRMEE",
  "clientId": 1,
  "vehiculeId": 1
}
```

**Résultat attendu:**
- Status: **400 Bad Request**
- Error: "La date de début doit être actuelle ou future"

---

## ❌ TEST 18: Modifier Réservation - CLIENT INTROUVABLE (400/404)

```
PUT http://localhost:9090/api/reservations/1
Content-Type: application/json

{
  "dateDebut": "2024-12-01",
  "dateFin": "2024-12-05",
  "statut": "CONFIRMEE",
  "clientId": 99999,
  "vehiculeId": 1
}
```

**Résultat attendu:**
- Status: **400 Bad Request** ou **404 Not Found**
- Error: "Client avec l'id 99999 introuvable"

---

## ❌ TEST 19: Modifier Réservation - VÉHICULE INTROUVABLE (400/404)

```
PUT http://localhost:9090/api/reservations/1
Content-Type: application/json

{
  "dateDebut": "2024-12-01",
  "dateFin": "2024-12-05",
  "statut": "CONFIRMEE",
  "clientId": 1,
  "vehiculeId": 99999
}
```

**Résultat attendu:**
- Status: **400 Bad Request** ou **404 Not Found**
- Error: "Véhicule avec l'id 99999 introuvable"

---

## ❌ TEST 20: Modifier Réservation INTROUVABLE (404)

```
PUT http://localhost:9090/api/reservations/99999
Content-Type: application/json

{
  "dateDebut": "2024-12-01",
  "dateFin": "2024-12-05",
  "statut": "CONFIRMEE",
  "clientId": 1,
  "vehiculeId": 1
}
```

**Résultat attendu:**
- Status: **404 Not Found**
- Error: "Réservation avec l'id 99999 introuvable"

---

## ✅ TEST 22: Créer Employé VALIDE (201 Created + EmployeDTO)

```
POST http://localhost:9090/api/employes
Content-Type: application/json

{
  "nom": "Dupont",
  "prenom": "Jean",
  "email": "jean.dupont@gmail.com",
  "telephone": "98765432",
  "roleEmploye": "MANAGER"
}
```

**Résultat attendu:**
- Status: **201 Created**
- Response: `EmployeDTO` avec tous les champs

---

## ✅ TEST 23: Affecter Employé à une Agence (200 OK)

```
PUT http://localhost:9090/api/employes/1/affecter-agence/7
```

**Résultat attendu:**
- Status: **200 OK**
- Response: `EmployeDTO` avec `"agenceId": 7` et détails de l'agence

---

## ✅ TEST 24: Affecter Véhicule à une Agence (200 OK)

```
PUT http://localhost:9090/api/vehicules/1/affecter-agence/7
```

**Résultat attendu:**
- Status: **200 OK**
- Response: `VehiculeDTO` avec `"agenceId": 7` et détails de l'agence

---

## ✅ TEST 25: Désaffecter Agence (200 OK + listes vides)

```
PUT http://localhost:9090/api/agences/7/desaffecter
```

**Résultat attendu:**
- Status: **200 OK**
- Response: `AgenceDTO` avec `"employeIds": []` et `"vehiculeIds": []`
```json
{
  "idAgence": 7,
  "nom": "Agence Test",
  "ville": "Tunis",
  "adresse": "123 Rue",
  "telephone": "71234567",
  "employeIds": [],
  "vehiculeIds": []
}
```

---

## ✅ TEST 26: Affecter Véhicule à une Agence (200 OK)

```
PUT http://localhost:9090/api/vehicules/1/affecter-agence/7
```

**Résultat attendu:**
- Status: **200 OK**
- Response: `VehiculeDTO` avec `"agenceId": 7`

---

## ✅ TEST 27: Désaffecter Véhicule d'une Agence (200 OK)

```
PUT http://localhost:9090/api/vehicules/1/desaffecter-agence
```

**Résultat attendu:**
- Status: **200 OK**
- Response: `VehiculeDTO` avec `"agenceId": null`

---

## ✅ TEST 28: Affecter Contrat à une Réservation (200 OK)

```
PUT http://localhost:9090/api/reservations/1/affecter-contrat/1
```

**Résultat attendu:**
- Status: **200 OK**
- Response: `ReservationResponseDTO` avec le contrat affecté

---

## ✅ TEST 29: Désaffecter Contrat d'une Réservation (200 OK)

```
PUT http://localhost:9090/api/reservations/1/desaffecter-contrat
```

**Résultat attendu:**
- Status: **200 OK**
- Response: `ReservationResponseDTO` avec `"contratId": null`

---

## ✅ TEST 30: Créer Réservation - DATE FIN < DATE DEBUT (validation échoue - 400)

```
POST http://localhost:9090/api/reservations
Content-Type: application/json

{
  "dateDebut": "2024-12-15",
  "dateFin": "2024-12-01",
  "statut": "CONFIRMEE",
  "clientId": 1,
  "vehiculeId": 1
}
```

**Résultat attendu:**
- Status: **400 Bad Request**
- Error: "La date de fin doit être postérieure à la date de début"

---

## ✅ TEST 31: Créer Réservation - DATE FIN = DATE DEBUT (validation échoue - 400)

```
POST http://localhost:9090/api/reservations
Content-Type: application/json

{
  "dateDebut": "2024-12-15",
  "dateFin": "2024-12-15",
  "statut": "CONFIRMEE",
  "clientId": 1,
  "vehiculeId": 1
}
```

**Résultat attendu:**
- Status: **400 Bad Request**
- Error: "La date de fin doit être postérieure à la date de début"

---

## ✅ TEST 32: Créer Réservation VALIDE - DATE FIN > DATE DEBUT (201 Created)

```
POST http://localhost:9090/api/reservations
Content-Type: application/json

{
  "dateDebut": "2024-12-01",
  "dateFin": "2024-12-05",
  "statut": "CONFIRMEE",
  "clientId": 1,
  "vehiculeId": 1
}
```

**Résultat attendu:**
- Status: **201 Created**
- Response: `ReservationResponseDTO` avec tous les champs

---

## ✅ TEST 33: Désaffecter Contrat d'une Réservation (200 OK)

```
PUT http://localhost:9090/api/reservations/1/desaffecter-contrat
```

**Résultat attendu:**
- Status: **200 OK**
- Response: `ReservationResponseDTO` avec `"contratId": null`
```json
{
  "id": 1,
  "dateDebut": "2024-12-01",
  "dateFin": "2024-12-05",
  "statut": "CONFIRMEE",
  "clientId": 1,
  "vehiculeId": 1,
  "contratId": null,
  "tarifEstime": 150.50
}
```

**Base de données:** `id_contrat` = `NULL`

---

## ✅ TEST 34: Désaffecter Véhicule d'une Réservation (200 OK)

```
PUT http://localhost:9090/api/reservations/1/desaffecter-vehicule
```

**Résultat attendu:**
- Status: **200 OK**
- Response: `ReservationResponseDTO` avec `"vehiculeId": null`
```json
{
  "id": 1,
  "dateDebut": "2024-12-01",
  "dateFin": "2024-12-05",
  "statut": "CONFIRMEE",
  "clientId": 1,
  "vehiculeId": null,
  "contratId": 1,
  "tarifEstime": 150.50
}
```

**Base de données:** `id_vehicule` = `NULL`

---

## ✅ TEST 35: Désaffecter Client d'une Réservation (200 OK)

```
PUT http://localhost:9090/api/reservations/1/desaffecter-client
```

**Résultat attendu:**
- Status: **200 OK**
- Response: `ReservationResponseDTO` avec `"clientId": null`
```json
{
  "id": 1,
  "dateDebut": "2024-12-01",
  "dateFin": "2024-12-05",
  "statut": "CONFIRMEE",
  "clientId": null,
  "vehiculeId": 1,
  "contratId": 1,
  "tarifEstime": 150.50
}
```

**Base de données:** `id_client` = `NULL`

---

## ✅ POINTS CLÉS À VÉRIFIER:

✅ **DTOs retournés** (pas d'entités JPA)
✅ **Validation Bean Validation** (@NotBlank, @Email)
✅ **Validation dates** (dateFin > dateDebut)
✅ **Status HTTP corrects** (201, 400, 200)
✅ **Messages d'erreur clairs**
✅ **HTTP Status 400** quand validation échoue
✅ **Désaffectation** (les colonnes sont mises à `NULL` dans la base)

---

---

# 🔍 EXERCICE 1 - TEST REST / POSTMAN — MÉTHODES DE RECHERCHE

**Objectif:** Exposer et tester les méthodes de recherche dérivées du repository.

---

## ✅ TEST 1.1: Véhicules d'une agence dans une ville donnée

```
GET http://localhost:9090/api/vehicules/ville/Tunis
```

**Description:** Récupère tous les véhicules dont l'agence est située à Tunis.

**Résultat attendu:**
- Status: **200 OK**
- Response: Array de `VehiculeDTO`

```json
[
  {
    "idVehicule": 1,
    "immatriculation": "TN1234",
    "marque": "Toyota",
    "modele": "Corolla",
    "categorie": "ÉCONOMIQUE",
    "tarifJournalier": 50.00,
    "statut": "DISPONIBLE",
    "agenceId": 1,
    "equipementIds": []
  },
  {
    "idVehicule": 2,
    "immatriculation": "TN5678",
    "marque": "Honda",
    "modele": "Civic",
    "categorie": "ÉCONOMIQUE",
    "tarifJournalier": 60.00,
    "statut": "DISPONIBLE",
    "agenceId": 1,
    "equipementIds": []
  }
]
```

---

## ✅ TEST 1.2: Véhicules d'un statut donné dans une agence donnée

```
GET http://localhost:9090/api/vehicules/statut/DISPONIBLE/agence/1
```

**Description:** Récupère tous les véhicules avec un statut DISPONIBLE de l'agence 1.

**Résultat attendu:**
- Status: **200 OK**
- Response: Array de `VehiculeDTO`

```json
[
  {
    "idVehicule": 1,
    "immatriculation": "TN1234",
    "marque": "Toyota",
    "modele": "Corolla",
    "categorie": "ÉCONOMIQUE",
    "tarifJournalier": 50.00,
    "statut": "DISPONIBLE",
    "agenceId": 1,
    "equipementIds": []
  }
]
```

---

## ✅ TEST 1.3: Véhicules d'un statut donné avec pagination

```
GET http://localhost:9090/api/vehicules/statut/DISPONIBLE?page=0&size=5
```

**Description:** Récupère les véhicules DISPONIBLES avec pagination (page 0, 5 éléments par page).

**Résultat attendu:**
- Status: **200 OK**
- Response: Objet `Page<VehiculeDTO>`

```json
{
  "content": [
    {
      "idVehicule": 1,
      "immatriculation": "TN1234",
      "marque": "Toyota",
      "modele": "Corolla",
      "categorie": "ÉCONOMIQUE",
      "tarifJournalier": 50.00,
      "statut": "DISPONIBLE",
      "agenceId": 1,
      "equipementIds": []
    }
  ],
  "pageable": {
    "pageNumber": 0,
    "pageSize": 5,
    "totalElements": 1,
    "totalPages": 1,
    "last": true,
    "first": true
  }
}
```

---

## ✅ TEST 1.4: Véhicules d'une ville et catégorie donnée

```
GET http://localhost:9090/api/vehicules/ville/Tunis/categorie/ÉCONOMIQUE
```

**Description:** Récupère tous les véhicules de catégorie ÉCONOMIQUE dans les agences de Tunis.

**Résultat attendu:**
- Status: **200 OK**
- Response: Array de `VehiculeDTO`

```json
[
  {
    "idVehicule": 1,
    "immatriculation": "TN1234",
    "marque": "Toyota",
    "modele": "Corolla",
    "categorie": "ÉCONOMIQUE",
    "tarifJournalier": 50.00,
    "statut": "DISPONIBLE",
    "agenceId": 1,
    "equipementIds": []
  }
]
```

---

## ✅ TEST 1.5: Vérifier le statut d'un véhicule identifié

```
GET http://localhost:9090/api/vehicules/1/exists-with-statut/DISPONIBLE
```

**Description:** Vérifie si le véhicule 1 existe avec le statut DISPONIBLE.

**Résultat attendu:**
- Status: **200 OK**
- Response: `true` ou `false`

```
true
```

---

## ✅ TEST 1.6: Compter les véhicules par statut

```
GET http://localhost:9090/api/vehicules/count/statut/DISPONIBLE
```

**Description:** Compte le nombre total de véhicules avec le statut DISPONIBLE.

**Résultat attendu:**
- Status: **200 OK**
- Response: Nombre entier

```
5
```

---

## ✅ TEST 1.7: Véhicules dont le tarif est inférieur à une valeur

```
GET http://localhost:9090/api/vehicules/tarif/less-than/60.00
```

**Description:** Récupère tous les véhicules avec un tarif journalier inférieur à 60.00.

**Résultat attendu:**
- Status: **200 OK**
- Response: Array de `VehiculeDTO`

```json
[
  {
    "idVehicule": 1,
    "immatriculation": "TN1234",
    "marque": "Toyota",
    "modele": "Corolla",
    "categorie": "ÉCONOMIQUE",
    "tarifJournalier": 50.00,
    "statut": "DISPONIBLE",
    "agenceId": 1,
    "equipementIds": []
  }
]
```

---

## ✅ TEST 1.8: Véhicules dont le tarif est supérieur à une valeur

```
GET http://localhost:9090/api/vehicules/tarif/greater-than/60.00
```

**Description:** Récupère tous les véhicules avec un tarif journalier supérieur à 60.00.

**Résultat attendu:**
- Status: **200 OK**
- Response: Array de `VehiculeDTO`

```json
[
  {
    "idVehicule": 3,
    "immatriculation": "TN9012",
    "marque": "BMW",
    "modele": "X5",
    "categorie": "LUXE",
    "tarifJournalier": 150.00,
    "statut": "DISPONIBLE",
    "agenceId": 1,
    "equipementIds": []
  }
]
```

---

## ✅ TEST 1.9: Trier les véhicules par tarif journalier croissant

```
GET http://localhost:9090/api/vehicules/sorted-by-tarif
```

**Description:** Récupère tous les véhicules triés par tarif journalier croissant.

**Résultat attendu:**
- Status: **200 OK**
- Response: Array de `VehiculeDTO` triés par tarif croissant

```json
[
  {
    "idVehicule": 1,
    "immatriculation": "TN1234",
    "marque": "Toyota",
    "modele": "Corolla",
    "categorie": "ÉCONOMIQUE",
    "tarifJournalier": 50.00,
    "statut": "DISPONIBLE",
    "agenceId": 1,
    "equipementIds": []
  },
  {
    "idVehicule": 2,
    "immatriculation": "TN5678",
    "marque": "Honda",
    "modele": "Civic",
    "categorie": "ÉCONOMIQUE",
    "tarifJournalier": 60.00,
    "statut": "DISPONIBLE",
    "agenceId": 1,
    "equipementIds": []
  },
  {
    "idVehicule": 3,
    "immatriculation": "TN9012",
    "marque": "BMW",
    "modele": "X5",
    "categorie": "LUXE",
    "tarifJournalier": 150.00,
    "statut": "DISPONIBLE",
    "agenceId": 1,
    "equipementIds": []
  }
]
```

---

## 📌 POINTS CLÉS À VÉRIFIER:

✅ **Endpoints REST correctement exposés**
✅ **Paramètres d'URL correctement récupérés**
✅ **DTOs retournés (pas d'entités JPA)**
✅ **Pagination fonctionnelle** (TEST 1.3)
✅ **Tri fonctionnel** (TEST 1.9)
✅ **Résultats corrects** pour chaque requête

---


---

# 🔍 EXERCICE 2 - TEST REST / POSTMAN — RECHERCHE DE CLIENTS

**Objectif:** Tester les méthodes de recherche pour les clients.

---

## ✅ TEST 2.1: Trouver un client par email

```
GET http://localhost:9090/api/clients/email/jean.dupont@gmail.com
```

**Description:** Récupère un client par son email.

**Résultat attendu:**
- Status: **200 OK**
- Response: `ClientDTO`

```json
{
  "idClient": 1,
  "nom": "Dupont",
  "prenom": "Jean",
  "email": "jean.dupont@gmail.com",
  "numTelephone": "98765432",
  "numPermis": "ABC123456",
  "adresse": "45 Avenue Mohamed Ali",
  "dateInscription": "2024-11-25"
}
```

**OU** email introuvable:
- Status: **404 Not Found**

---

## ✅ TEST 2.2: Trouver un client par numéro de permis

```
GET http://localhost:9090/api/clients/numpermis/ABC123456
```

**Description:** Récupère un client par son numéro de permis.

**Résultat attendu:**
- Status: **200 OK**
- Response: `ClientDTO`

```json
{
  "idClient": 1,
  "nom": "Dupont",
  "prenom": "Jean",
  "email": "jean.dupont@gmail.com",
  "numTelephone": "98765432",
  "numPermis": "ABC123456",
  "adresse": "45 Avenue Mohamed Ali",
  "dateInscription": "2024-11-25"
}
```

**OU** numéro introuvable:
- Status: **404 Not Found**

---

## ✅ TEST 2.3: Trouver clients dont le nom contient une chaîne

```
GET http://localhost:9090/api/clients/nom-containing/Dup
```

**Description:** Récupère tous les clients dont le nom contient "Dup".

**Résultat attendu:**
- Status: **200 OK**
- Response: Array de `ClientDTO`

```json
[
  {
    "idClient": 1,
    "nom": "Dupont",
    "prenom": "Jean",
    "email": "jean.dupont@gmail.com",
    "numTelephone": "98765432",
    "numPermis": "ABC123456",
    "adresse": "45 Avenue Mohamed Ali",
    "dateInscription": "2024-11-25"
  },
  {
    "idClient": 2,
    "nom": "Duprès",
    "prenom": "Marie",
    "email": "marie.dupres@gmail.com",
    "numTelephone": "87654321",
    "numPermis": "XYZ789012",
    "adresse": "10 Rue du Lac",
    "dateInscription": "2024-11-24"
  }
]
```

---

## ✅ TEST 2.4: Vérifier l'existence d'un client par email

```
GET http://localhost:9090/api/clients/email-exists/jean.dupont@gmail.com
```

**Description:** Vérifie si un client existe avec cet email.

**Résultat attendu:**
- Status: **200 OK**
- Response: `true` ou `false`

```
true
```

---

# 🔍 EXERCICE 3 - TEST REST / POSTMAN — RECHERCHE DE RÉSERVATIONS

**Objectif:** Tester les méthodes de recherche pour les réservations.

---

## ✅ TEST 3.1: Trouver réservations d'un client

```
GET http://localhost:9090/api/reservations/client/1
```

**Description:** Récupère toutes les réservations du client 1.

**Résultat attendu:**
- Status: **200 OK**
- Response: Array de `ReservationResponseDTO`

```json
[
  {
    "id": 1,
    "dateDebut": "2024-12-01",
    "dateFin": "2024-12-05",
    "statut": "CONFIRMEE",
    "clientId": 1,
    "vehiculeId": 1,
    "contratId": 1,
    "tarifEstime": 250.00
  },
  {
    "id": 2,
    "dateDebut": "2024-12-10",
    "dateFin": "2024-12-15",
    "statut": "EN_ATTENTE",
    "clientId": 1,
    "vehiculeId": 2,
    "contratId": null,
    "tarifEstime": 300.00
  }
]
```

---

## ✅ TEST 3.2: Trouver réservations d'un véhicule avec statut différent

```
GET http://localhost:9090/api/reservations/vehicule/1/statut-not/ANNULEE
```

**Description:** Récupère toutes les réservations du véhicule 1 qui ne sont PAS annulées.

**Résultat attendu:**
- Status: **200 OK**
- Response: Array de `ReservationResponseDTO`

```json
[
  {
    "id": 1,
    "dateDebut": "2024-12-01",
    "dateFin": "2024-12-05",
    "statut": "CONFIRMEE",
    "clientId": 1,
    "vehiculeId": 1,
    "contratId": 1,
    "tarifEstime": 250.00
  }
]
```

---

## ✅ TEST 3.3: Trouver réservations avec un statut donné

```
GET http://localhost:9090/api/reservations/statut/CONFIRMEE
```

**Description:** Récupère toutes les réservations avec le statut CONFIRMEE.

**Résultat attendu:**
- Status: **200 OK**
- Response: Array de `ReservationResponseDTO`

```json
[
  {
    "id": 1,
    "dateDebut": "2024-12-01",
    "dateFin": "2024-12-05",
    "statut": "CONFIRMEE",
    "clientId": 1,
    "vehiculeId": 1,
    "contratId": 1,
    "tarifEstime": 250.00
  },
  {
    "id": 3,
    "dateDebut": "2024-12-20",
    "dateFin": "2024-12-25",
    "statut": "CONFIRMEE",
    "clientId": 2,
    "vehiculeId": 3,
    "contratId": 2,
    "tarifEstime": 450.00
  }
]
```

---

## ✅ TEST 3.4: Trouver réservations entre deux dates

```
GET http://localhost:9090/api/reservations/date-between?debut=2024-12-01&fin=2024-12-15
```

**Description:** Récupère toutes les réservations dont la date de début est entre 2024-12-01 et 2024-12-15.

**Résultat attendu:**
- Status: **200 OK**
- Response: Array de `ReservationResponseDTO`

```json
[
  {
    "id": 1,
    "dateDebut": "2024-12-01",
    "dateFin": "2024-12-05",
    "statut": "CONFIRMEE",
    "clientId": 1,
    "vehiculeId": 1,
    "contratId": 1,
    "tarifEstime": 250.00
  },
  {
    "id": 2,
    "dateDebut": "2024-12-10",
    "dateFin": "2024-12-15",
    "statut": "EN_ATTENTE",
    "clientId": 1,
    "vehiculeId": 2,
    "contratId": null,
    "tarifEstime": 300.00
  }
]
```

---

## ✅ TEST 3.5: Trouver réservations après une date donnée

```
GET http://localhost:9090/api/reservations/date-after/2024-12-10
```

**Description:** Récupère toutes les réservations dont la date de fin est après 2024-12-10.

**Résultat attendu:**
- Status: **200 OK**
- Response: Array de `ReservationResponseDTO`

```json
[
  {
    "id": 1,
    "dateDebut": "2024-12-01",
    "dateFin": "2024-12-05",
    "statut": "CONFIRMEE",
    "clientId": 1,
    "vehiculeId": 1,
    "contratId": 1,
    "tarifEstime": 250.00
  },
  {
    "id": 2,
    "dateDebut": "2024-12-10",
    "dateFin": "2024-12-15",
    "statut": "EN_ATTENTE",
    "clientId": 1,
    "vehiculeId": 2,
    "contratId": null,
    "tarifEstime": 300.00
  },
  {
    "id": 3,
    "dateDebut": "2024-12-20",
    "dateFin": "2024-12-25",
    "statut": "CONFIRMEE",
    "clientId": 2,
    "vehiculeId": 3,
    "contratId": 2,
    "tarifEstime": 450.00
  }
]
```

---

## ✅ TEST 3.6: Trouver réservations avec statut et agence

```
GET http://localhost:9090/api/reservations/statut/CONFIRMEE/agence/1
```

**Description:** Récupère toutes les réservations CONFIRMEES pour les véhicules de l'agence 1.

**Résultat attendu:**
- Status: **200 OK**
- Response: Array de `ReservationResponseDTO`

```json
[
  {
    "id": 1,
    "dateDebut": "2024-12-01",
    "dateFin": "2024-12-05",
    "statut": "CONFIRMEE",
    "clientId": 1,
    "vehiculeId": 1,
    "contratId": 1,
    "tarifEstime": 250.00
  }
]
```

---

## ✅ TEST 3.7: Vérifier l'existence d'une réservation avec véhicule et statut

```
GET http://localhost:9090/api/reservations/vehicule/1/exists-with-statut/CONFIRMEE
```

**Description:** Vérifie si existe une réservation pour le véhicule 1 avec le statut CONFIRMEE.

**Résultat attendu:**
- Status: **200 OK**
- Response: `true` ou `false`

```
true
```

---

# 🔍 EXERCICE 4 - TEST REST / POSTMAN — RECHERCHE D'EMPLOYÉS

**Objectif:** Tester les méthodes de recherche pour les employés.

---

## ✅ TEST 4.1: Trouver employés d'une agence par nom

```
GET http://localhost:9090/api/employes/agence/Agence%20Tunis%20Centre
```

**Description:** Récupère tous les employés de l'agence "Agence Tunis Centre".

**Résultat attendu:**
- Status: **200 OK**
- Response: Array de `EmployeDTO`

```json
[
  {
    "idEmploye": 1,
    "nom": "Dupont",
    "prenom": "Jean",
    "role": "MANAGER",
    "agenceId": 1,
    "agenceDetails": {
      "idAgence": 1,
      "nom": "Agence Tunis Centre",
      "ville": "Tunis",
      "adresse": "123 Rue de la République",
      "telephone": "71234567"
    }
  },
  {
    "idEmploye": 2,
    "nom": "Dupont",
    "prenom": "Marie",
    "role": "RECEPTIONNISTE",
    "agenceId": 1,
    "agenceDetails": {
      "idAgence": 1,
      "nom": "Agence Tunis Centre",
      "ville": "Tunis",
      "adresse": "123 Rue de la République",
      "telephone": "71234567"
    }
  }
]
```

---

## ✅ TEST 4.2: Trouver employés d'une agence avec un rôle spécifique

```
GET http://localhost:9090/api/employes/agence/1/role/MANAGER
```

**Description:** Récupère tous les employés de l'agence 1 avec le rôle MANAGER.

**Résultat attendu:**
- Status: **200 OK**
- Response: Array de `EmployeDTO`

```json
[
  {
    "idEmploye": 1,
    "nom": "Dupont",
    "prenom": "Jean",
    "role": "MANAGER",
    "agenceId": 1,
    "agenceDetails": {
      "idAgence": 1,
      "nom": "Agence Tunis Centre",
      "ville": "Tunis",
      "adresse": "123 Rue de la République",
      "telephone": "71234567"
    }
  }
]
```

---

## ✅ TEST 4.3: Trouver employés dont le nom contient une chaîne

```
GET http://localhost:9090/api/employes/nom-containing/Dup
```

**Description:** Récupère tous les employés dont le nom contient "Dup".

**Résultat attendu:**
- Status: **200 OK**
- Response: Array de `EmployeDTO`

```json
[
  {
    "idEmploye": 1,
    "nom": "Dupont",
    "prenom": "Jean",
    "role": "MANAGER",
    "agenceId": 1,
    "agenceDetails": {
      "idAgence": 1,
      "nom": "Agence Tunis Centre",
      "ville": "Tunis",
      "adresse": "123 Rue de la République",
      "telephone": "71234567"
    }
  },
  {
    "idEmploye": 2,
    "nom": "Dupont",
    "prenom": "Marie",
    "role": "RECEPTIONNISTE",
    "agenceId": 1,
    "agenceDetails": {
      "idAgence": 1,
      "nom": "Agence Tunis Centre",
      "ville": "Tunis",
      "adresse": "123 Rue de la République",
      "telephone": "71234567"
    }
  }
]
```

---

## 📌 POINTS CLÉS À VÉRIFIER:

✅ **Endpoints REST correctement exposés**
✅ **Paramètres d'URL correctement récupérés**
✅ **DTOs retournés (pas d'entités JPA)**
✅ **Recherche par email fonctionnelle** (Exercice 2)
✅ **Recherche par numéro de permis fonctionnelle** (Exercice 2)
✅ **Recherche LIKE fonctionnelle** (Exercice 2 et 4)
✅ **Recherche par statut fonctionnelle** (Exercice 3)
✅ **Recherche par intervalle de dates fonctionnelle** (Exercice 3)
✅ **Recherche avec deux critères fonctionnelle** (Exercice 3 et 4)
✅ **Résultats corrects** pour chaque requête

---

