# Elhassani-Omayma-Exam-JEE

> Examen Architecture Distribuée et Middleware - ENSET Mohammedia
> Université Hassan II - Filières d'ingénieurs GLSID / II-BDCC - Pr. YOUSSFI
> **Étudiante : Elhassani Omayma**

Application Web JEE de **gestion des contrats d'assurance**, basée sur Spring Boot et Angular.

---

## Sommaire
- [Règles de gestion](#règles-de-gestion)
- [Architecture technique](#architecture-technique)
- [Diagramme de classes](#diagramme-de-classes)
- [Structure du projet](#structure-du-projet)
- [Lancement](#lancement)

## Règles de gestion

- Un **client** peut souscrire plusieurs **contrats d'assurance**.
- Trois types de contrats : **Automobile**, **Habitation**, **Santé**.
- Un contrat d'assurance peut avoir plusieurs **paiements**.
- Un client : `id`, `nom`, `email`.
- Un contrat : `id`, `dateSouscription`, `statut` (En cours / Validé / Résilié), `dateValidation`, `montantCotisation`, `dureeContrat`, `tauxCouverture`.
- Contrat **Automobile** : + `numeroImmatriculation`, `marqueVehicule`, `modeleVehicule`.
- Contrat **Habitation** : + `typeLogement` (Appartement / Maison / Local commercial), `adresseLogement`, `superficie`.
- Contrat **Santé** : + `niveauCouverture` (Basique / Intermédiaire / Premium), `nombrePersonnesCouvertes`.
- Un **paiement** : `id`, `date`, `montant`, `type` (Mensualité / Paiement annuel / Paiement exceptionnel).

## Architecture technique

![Architecture](docs/architecture-technique.svg)

L'application est organisée en couches :

- **Couche DAO** : Spring Data JPA, Hibernate, JDBC (interfaces `*Repository`).
- **Couche Service** : interface `AssuranceService` + implémentation `AssuranceServiceImpl`, utilisation de **DTOs** et **Mappers**.
- **Couche Web** : Spring MVC avec `@RestController`, documentée via **Swagger/OpenAPI**.
- **Sécurité** : Spring Security + **JWT** avec 3 rôles (`ROLE_CLIENT`, `ROLE_EMPLOYE`, `ROLE_ADMIN`).
- **Frontend** : Application Angular consommant les API REST avec JwtInterceptor + AuthGuard.
- **Base de données** : H2 (dev) / MySQL (prod).

## Diagramme de classes

![Diagramme de classes](docs/diagramme-classes.svg)

Stratégie d'héritage JPA retenue : **SINGLE_TABLE** avec colonne discriminante `TYPE_CONTRAT` (valeurs `AUTO`, `HABITATION`, `SANTE`).

## Structure du projet

```
Elhassani-Omayma-Exam-JEE/
├── backend/                      Projet Spring Boot
│   ├── pom.xml                   groupId : ma.elhassani.omayma
│   └── src/main/java/ma/elhassani/omayma/assurance/
│       ├── entities/             Client, ContratAssurance, ContratAssuranceAutomobile,
│       │                         ContratAssuranceHabitation, ContratAssuranceSante, Paiement
│       ├── enums/                StatutContrat, TypePaiement, TypeLogement, NiveauCouverture
│       ├── repositories/         Spring Data JPA
│       ├── dtos/                 DTOs de la couche service
│       ├── mappers/              Mappers Entity ↔ DTO
│       ├── services/             AssuranceService (interface + Impl)
│       ├── exceptions/           Exceptions métier
│       ├── security/             Spring Security + JWT
│       └── web/                  REST Controllers
├── frontend/                     Projet Angular
└── docs/                         Diagrammes et rapport
```

## Lancement

### Backend
```bash
cd backend
./mvnw spring-boot:run
```
- API : http://localhost:8085
- Swagger UI : http://localhost:8085/swagger-ui.html

### Frontend
```bash
cd frontend
npm install
ng serve
```
- Application : http://localhost:4200

## Comptes de test
| Username | Password | Rôles |
|---|---|---|
| admin | 12345 | ROLE_ADMIN |
| employe | 12345 | ROLE_EMPLOYE |
| client1 | 12345 | ROLE_CLIENT |
