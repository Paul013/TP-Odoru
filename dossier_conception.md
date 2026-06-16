# Dossier de Conception — Application Odoru

---

## 1. Présentation du projet

Odoru est une application de gestion d'une école de danse. Elle permet de gérer les utilisateurs (élèves, enseignants, secrétaires, président), les cours, les compétitions, les présences par badgeage NFC, et les résultats de compétition.

L'application est exposée sous forme d'**API REST** consommable via Swagger UI à l'adresse `http://localhost:8080/swagger-ui/index.html`.

---

## 2. Architecture générale

L'application suit une **architecture en couches** stricte :

```
[Client HTTP / Swagger]
        │
        ▼
  exposition/        ← Contrôleurs REST (@RestController)
        │
        ▼
    metier/          ← Services métier (@Service)
        │
        ▼
      dao/           ← Repositories Spring Data JPA (@Repository)
        │
        ▼
  [Base de données MySQL]
```

| Couche | Rôle |
|--------|------|
| `entities` | Modèle de données JPA (mapping objet-relationnel) |
| `dao` | Accès base de données via Spring Data JPA |
| `metier` | Logique métier, règles et validations |
| `exposition` | Points d'entrée HTTP, désérialisation des requêtes |
| `export` | DTOs d'entrée (`Import`) et de sortie (`Export`) |
| `utilities` | Exceptions métier personnalisées |

**Justification :** cette séparation garantit que la logique métier est indépendante du protocole HTTP, facilitant les tests unitaires des services sans démarrer le serveur.

---

## 3. Modèle de données

### 3.1 Entités et relations

| Entité | Description |
|--------|-------------|
| `Utilisateur` | Acteur du système avec un rôle parmi `ELEVE`, `ENSEIGNANT`, `SECRETAIRE`, `PRESIDENT` |
| `Adresse` | Valeur embarquée dans `Utilisateur` (pas de table propre) |
| `Badge` | Badge NFC/RFID, optionnellement associé à un élève (relation 1-1) |
| `Session` | Classe abstraite parente de `Cours` et `Competition` |
| `Cours` | Session de danse avec suivi de présence par badgeage |
| `Competition` | Session compétitive avec saisie de notes |
| `Presence` | Enregistrement du badgeage d'un élève à un cours |
| `ResultatCompetition` | Note d'un élève pour une compétition |

### 3.2 Choix d'héritage : `Session` → `Cours` / `Competition`

Stratégie choisie : **`InheritanceType.JOINED`**

Chaque sous-type (`Cours`, `Competition`) possède sa propre table liée à `session` par clé étrangère. Les colonnes communes (titre, lieu, date, etc.) sont dans `session`, les spécificités dans les tables filles.

**Justification :** évite les colonnes nullables imposées par `SINGLE_TABLE`, garantit l'intégrité des données, et reste lisible dans la base.

### 3.3 Adresse embarquée (`@Embedded`)

L'adresse est stockée directement dans la table `utilisateur` (colonnes `num_rue`, `nom_rue`, `ville`, `pays`).

**Justification :** l'adresse n'a pas d'existence indépendante d'un utilisateur. Créer une table dédiée aurait introduit une jointure inutile sans valeur ajoutée métier.

---

## 4. Schéma de la base de données

```sql
-- Table principale des utilisateurs
CREATE TABLE utilisateur (
    num_utilisateur  INT            NOT NULL AUTO_INCREMENT,
    role             ENUM('ELEVE','ENSEIGNANT','PRESIDENT','SECRETAIRE') NOT NULL,
    nom              VARCHAR(255)   NOT NULL,
    prenom           VARCHAR(255)   NOT NULL,
    email            VARCHAR(255)   NOT NULL UNIQUE,
    mdp              VARCHAR(255)   NOT NULL,
    num_rue          VARCHAR(255)   NOT NULL,
    nom_rue          VARCHAR(255)   NOT NULL,
    ville            VARCHAR(255)   NOT NULL,
    pays             VARCHAR(255)   NOT NULL,
    nv_expertise     INT            NOT NULL CHECK (nv_expertise >= 1 AND nv_expertise <= 5),
    PRIMARY KEY (num_utilisateur)
) ENGINE=InnoDB;

-- Badge NFC/RFID (relation 1-1 optionnelle avec un utilisateur)
CREATE TABLE badge (
    id               BIGINT         NOT NULL AUTO_INCREMENT,
    code_badge       VARCHAR(255)   NOT NULL UNIQUE,
    utilisateur_id   INT            UNIQUE,
    PRIMARY KEY (id),
    FOREIGN KEY (utilisateur_id) REFERENCES utilisateur(num_utilisateur)
) ENGINE=InnoDB;

-- Table mère des sessions (héritage JOINED)
CREATE TABLE session (
    id               BIGINT         NOT NULL AUTO_INCREMENT,
    titre            VARCHAR(255)   NOT NULL,
    nv_cible         INT            NOT NULL CHECK (nv_cible >= 1 AND nv_cible <= 5),
    lieu             VARCHAR(255)   NOT NULL,
    duree_minutes    INT            NOT NULL CHECK (duree_minutes > 0),
    date             DATETIME(6)    NOT NULL,
    enseignant_id    INT            NOT NULL,
    PRIMARY KEY (id),
    FOREIGN KEY (enseignant_id) REFERENCES utilisateur(num_utilisateur)
) ENGINE=InnoDB;

-- Cours : sous-type de Session
CREATE TABLE cours (
    id               BIGINT         NOT NULL,
    PRIMARY KEY (id),
    FOREIGN KEY (id) REFERENCES session(id)
) ENGINE=InnoDB;

-- Compétition : sous-type de Session
CREATE TABLE competition (
    id               BIGINT         NOT NULL,
    PRIMARY KEY (id),
    FOREIGN KEY (id) REFERENCES session(id)
) ENGINE=InnoDB;

-- Présence d'un élève à un cours (badgeage NFC)
CREATE TABLE presence (
    id                    BIGINT      NOT NULL AUTO_INCREMENT,
    eleve_id              INT         NOT NULL,
    cours_id              BIGINT      NOT NULL,
    date_heure_badgeage   DATETIME(6) NOT NULL,
    PRIMARY KEY (id),
    UNIQUE (eleve_id, cours_id),
    FOREIGN KEY (eleve_id)  REFERENCES utilisateur(num_utilisateur),
    FOREIGN KEY (cours_id)  REFERENCES cours(id)
) ENGINE=InnoDB;

-- Résultat d'un élève à une compétition
CREATE TABLE resultat_competition (
    id               BIGINT         NOT NULL AUTO_INCREMENT,
    note             DOUBLE         NOT NULL CHECK (note >= 1.0 AND note <= 10.0),
    utilisateur_id   INT            NOT NULL,
    competition_id   BIGINT         NOT NULL,
    PRIMARY KEY (id),
    UNIQUE (utilisateur_id, competition_id),
    FOREIGN KEY (utilisateur_id) REFERENCES utilisateur(num_utilisateur),
    FOREIGN KEY (competition_id) REFERENCES competition(id)
) ENGINE=InnoDB;
```

---

## 5. API REST — Référence des endpoints

### 5.1 Utilisateurs — `/api/utilisateurs`

| Méthode | URL | Description | Codes HTTP |
|---------|-----|-------------|------------|
| `GET` | `/api/utilisateurs` | Lister tous les utilisateurs | 200 |
| `GET` | `/api/utilisateurs/{id}` | Récupérer un utilisateur | 200, 404 |
| `POST` | `/api/utilisateurs` | Créer un utilisateur | 200, 409 |
| `GET` | `/api/utilisateurs/role/{role}` | Utilisateurs par rôle | 200 |
| `GET` | `/api/utilisateurs/inscrits/{niveau}` | Élèves inscrits à un niveau | 200 |

### 5.2 Cours — `/api/cours`

| Méthode | URL | Description | Codes HTTP |
|---------|-----|-------------|------------|
| `GET` | `/api/cours` | Lister tous les cours | 200 |
| `GET` | `/api/cours/{id}` | Récupérer un cours | 200, 404 |
| `POST` | `/api/cours` | Créer un cours | 200, 403, 400, 404 |
| `GET` | `/api/cours/niveau/{niveau}` | Cours par niveau | 200 |
| `GET` | `/api/cours/enseignant/{id}` | Cours d'un enseignant | 200 |
| `GET` | `/api/cours/{id}/inscrits` | Élèves inscrits au cours | 200, 404 |
| `GET` | `/api/cours/{id}/presences` | Présences réelles au cours | 200, 404 |
| `GET` | `/api/cours/suivis/{id}` | Cours suivis par un élève | 200 |

### 5.3 Compétitions — `/api/competitions`

| Méthode | URL | Description | Codes HTTP |
|---------|-----|-------------|------------|
| `GET` | `/api/competitions` | Lister toutes les compétitions | 200 |
| `GET` | `/api/competitions/{id}` | Récupérer une compétition | 200, 404 |
| `POST` | `/api/competitions` | Créer une compétition | 200, 403, 400, 404 |
| `POST` | `/api/competitions/resultats` | Saisir un résultat | 200, 400, 403, 404, 409 |
| `GET` | `/api/competitions/niveau/{niveau}` | Compétitions par niveau | 200 |
| `GET` | `/api/competitions/enseignant/{id}` | Compétitions d'un enseignant | 200 |

### 5.4 Badges — `/api/badges`

| Méthode | URL | Description | Codes HTTP |
|---------|-----|-------------|------------|
| `GET` | `/api/badges/{code}` | Récupérer un badge | 200, 404 |
| `POST` | `/api/badges/association` | Associer un badge à un élève | 200, 403, 404, 409 |
| `POST` | `/api/badges/dissociation` | Dissocier un badge | 200, 403, 404 |

### 5.5 Présences — `/api/presences`

| Méthode | URL | Description | Codes HTTP |
|---------|-----|-------------|------------|
| `POST` | `/api/presences/badgeage` | Simuler un badgeage NFC | 200, 400, 403, 404, 409 |

### 5.6 Statistiques — `/api/statistiques`

| Méthode | URL | Description | Codes HTTP |
|---------|-----|-------------|------------|
| `GET` | `/api/statistiques/cours/nombre` | Nombre total de cours | 200 |
| `GET` | `/api/statistiques/cours/moyenne-presences` | Moyenne de présences par cours | 200 |

---

## 6. Règles métier

### Gestion des rôles et droits d'accès

| Action | Rôle requis |
|--------|-------------|
| Créer un cours / compétition | `ENSEIGNANT` ou `PRESIDENT` |
| Saisir un résultat de compétition | `ENSEIGNANT` ou `PRESIDENT` |
| Associer / dissocier un badge | `SECRETAIRE` ou `PRESIDENT` |
| Badger sur un cours | `ELEVE` (via badge NFC) |

### Inscription automatique aux sessions

Un élève est automatiquement inscrit à toutes les sessions dont le `nvCible` correspond à son `nvExpertise`. Il n'y a pas de table d'inscription explicite : la correspondance est calculée dynamiquement.

### Contraintes de validité

- Le niveau d'expertise est compris entre 1 et 5
- La note de compétition est comprise entre 1,0 et 10,0 avec une précision de 0,1
- L'email doit respecter le format `^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\.[A-Za-z]{2,}$`
- L'enseignant responsable d'une session doit avoir un niveau d'expertise >= au `nvCible`
- Un élève ne peut badger qu'une seule fois par cours (contrainte `UNIQUE` en base)
- Un élève ne peut avoir qu'un seul résultat par compétition (contrainte `UNIQUE` en base)

---

## 7. Gestion des erreurs

Un `@ControllerAdvice` centralisé (`GestionnaireExceptions`) intercepte toutes les exceptions métier et retourne une réponse JSON structurée.

**Format de réponse en cas d'erreur :**

```json
{
  "message": "Utilisateur introuvable",
  "exceptionType": "UtilisateurInexistantException"
}
```

**Correspondance exception -> code HTTP :**

| Exception | Code HTTP |
|-----------|-----------|
| `UtilisateurInexistantException` | 404 Not Found |
| `CoursInexistantException` | 404 Not Found |
| `CompetitionInexistanteException` | 404 Not Found |
| `BadgeInexistantException` | 404 Not Found |
| `EmailDejaUtiliseException` | 409 Conflict |
| `BadgeDejaExistantException` | 409 Conflict |
| `BadgeDejaAssocieException` | 409 Conflict |
| `PresenceDejaEnregistreeException` | 409 Conflict |
| `ResultatDejaExistantException` | 409 Conflict |
| `AccesInterditException` | 403 Forbidden |
| `NoteInvalideException` | 400 Bad Request |
| `NiveauInvalideException` | 400 Bad Request |
| `EleveNonInscritException` | 400 Bad Request |
| `PorteurBadgeInexistantException` | 400 Bad Request |
| Toute autre exception | 500 Internal Server Error |

---

## 8. Choix techniques justifiés

| Choix | Justification |
|-------|---------------|
| **Spring Boot 4 / Java 21** | Framework standard pour API REST JVM, démarrage rapide, écosystème mature |
| **Spring Data JPA + Hibernate** | Abstraction de l'accès BD, requêtes dérivées des noms de méthodes (`findByEmail`, `findByRoleAndNvExpertise`) |
| **MySQL** | SGBD relationnel robuste, support natif de l'héritage JOINED via InnoDB |
| **`@GeneratedValue(IDENTITY)`** | Délègue la génération des IDs à l'auto-incrément MySQL, évite les conflits si un ID est envoyé par le client |
| **`@Embedded` pour `Adresse`** | Valeur sans identité propre, stockée dans la même table que l'utilisateur sans jointure |
| **`InheritanceType.JOINED`** | Évite les colonnes nullables de `SINGLE_TABLE`, préserve l'intégrité référentielle |
| **Lombok** | Élimine le boilerplate (getters, setters, constructeurs) sans impact sur le comportement |
| **DTOs `Import`** | Découple le modèle API du modèle JPA, protège contre l'envoi d'IDs non désirés par le client |
| **Springdoc/Swagger UI** | Documentation interactive de l'API générée automatiquement depuis les annotations |
| **`@ControllerAdvice`** | Centralisation de la gestion d'erreurs, réponses HTTP cohérentes dans toute l'application |

---

## 9. Plan de tests

### Tests réalisés via Swagger UI

| Cas de test | Endpoint | Données | Résultat attendu |
|-------------|----------|---------|------------------|
| Créer un utilisateur valide | `POST /api/utilisateurs` | email valide, nvExpertise=2 | 200 + utilisateur créé avec ID généré |
| Email déjà utilisé | `POST /api/utilisateurs` | même email qu'un existant | 409 Conflict |
| Email invalide | `POST /api/utilisateurs` | `test@` | 400 Bad Request |
| Récupérer utilisateur existant | `GET /api/utilisateurs/{id}` | ID valide | 200 + données |
| Récupérer utilisateur inexistant | `GET /api/utilisateurs/{id}` | ID inexistant | 404 Not Found |
| Créer cours par un élève | `POST /api/cours` | numActeur = ID d'un élève | 403 Forbidden |
| Créer cours niveau > enseignant | `POST /api/cours` | nvCible=5, enseignant nvExpertise=2 | 400 Bad Request |
| Associer badge par un élève | `POST /api/badges/association` | numActeur = ID d'un élève | 403 Forbidden |
| Badge déjà associé | `POST /api/badges/association` | badge déjà pris | 409 Conflict |
| Badgeage valide | `POST /api/presences/badgeage` | badge valide + cours de bon niveau | 200 + présence créée |
| Double badgeage | `POST /api/presences/badgeage` | même badge + même cours | 409 Conflict |
| Note hors plage | `POST /api/competitions/resultats` | note = 11 | 400 Bad Request |
| Note avec précision invalide | `POST /api/competitions/resultats` | note = 5.55 | 400 Bad Request |

---

## 10. Stack technique

| Technologie | Version | Usage |
|-------------|---------|-------|
| Java | 21 | Langage principal |
| Spring Boot | 4.0.3 | Framework applicatif |
| Spring Data JPA | 4.0.3 | Accès base de données |
| Hibernate | 7.2.4 | ORM (implémentation JPA) |
| MySQL | 8.0.41 | Base de données |
| Lombok | 1.18.42 | Réduction du boilerplate |
| Springdoc OpenAPI | 2.8.3 | Documentation Swagger UI |
| JUnit 5 | (via Spring Boot) | Framework de tests |