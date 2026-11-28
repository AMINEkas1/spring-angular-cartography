# 🗺️ Système Cartographique Client-Serveur — Visualisation Géographique Interactive

![Java](https://img.shields.io/badge/Java_17+-ED8B00?style=flat&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?style=flat&logo=springboot&logoColor=white)
![Angular](https://img.shields.io/badge/Angular_17-DD0031?style=flat&logo=angular&logoColor=white)
![TypeScript](https://img.shields.io/badge/TypeScript-3178C6?style=flat&logo=typescript&logoColor=white)
![Leaflet](https://img.shields.io/badge/Leaflet-199900?style=flat&logo=leaflet&logoColor=white)
![RxJS](https://img.shields.io/badge/RxJS-B7178C?style=flat&logo=reactivex&logoColor=white)

Plateforme web fullstack d'affichage, de filtrage et d'exploitation de données géographiques reposant sur une architecture client-serveur découplée (**Spring Boot** / **Angular 17** / **Leaflet**).  
*Projet réalisé dans le cadre du module d'architecture logicielle encadré par **Capgemini** au sein du cycle d'ingénieur informatique à **Polytech Tours**.*

> **Note :** Ce dépôt a été transféré depuis le dépôt GitLab universitaire de Polytech Tours à des fins de présentation portfolio.

---

## ✨ Fonctionnalités Principales

- **Carte Interactive Dynamique (Leaflet) :** Affichage fluide de points d'intérêt, zones géographiques et calques cartographiques avec navigation zoom/pan et info-bulles détaillées.
- **Filtrage & Recherche Spatiale :** Sélection multicritère des entités géographiques et mise à jour réactive de l'affichage sans rechargement de page.
- **API REST Découplée :** Exposition structurée des ressources géographiques via des endpoints REST sécurisés et normalisés.
- **Isolation des Données (Pattern DTO) :** Séparation stricte entre le modèle de persistance métier et les objets exposés au client afin de maîtriser le contrat d'interface et la performance des échanges réseau.

---

## 🛠️ Stack Technique & Architecture

### Backend — Java / Spring Boot
- **Framework :** Spring Boot (Spring Web, Spring Data)
- **Architecture en couches :** `Controller` → `Service` → `Repository`, couplée à des **DTOs (Data Transfer Objects)** et mappers dédiés.
- **Build & Qualité :** Maven, tests unitaires avec JUnit.

### Frontend — Angular 17 / TypeScript
- **Framework :** Angular 17 (architecture modulaire / composants standalone, services injectables).
- **Programmation Réactive :** Gestion des appels HTTP asynchrones et des flux d'événements utilisateurs via **RxJS** (`Observable`, opérateurs de transformation et de filtrage).
- **Cartographie :** Intégration de **Leaflet** pour le rendu cartographique et l'interaction avec les marqueurs et couches GeoJSON.

```text
gis-cartography-platform/
├── backend/                     # API REST Spring Boot
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/.../
│   │   │   │   ├── controller/  # Endpoints REST
│   │   │   │   ├── service/     # Logique métier et traitements géographiques
│   │   │   │   ├── dto/         # Objets de transfert (isolation des données)
│   │   │   │   ├── model/       # Entités du domaine
│   │   │   │   └── repository/  # Accès aux données
│   │   │   └── resources/       # Configuration application.properties / application.yml
│   │   └── test/                # Tests unitaires et d'intégration
│   └── pom.xml
└── frontend/                    # Application SPA Angular 17
    ├── src/
    │   ├── app/
    │   │   ├── components/      # Composants carte Leaflet, filtres, panneaux de détails
    │   │   ├── services/        # Services HTTP (HttpClient + RxJS)
    │   │   └── models/          # Interfaces TypeScript alignées sur les DTOs
    │   └── environments/
    └── package.json
```

---

## 👨‍💻 Contributions Principales (Amine KASSEMI)

- Conception et structuration de l'**API REST Spring Boot** avec mise en place des **DTOs** pour découpler le modèle interne de l'API publique.
- Développement des services et composants **Angular 17** en **TypeScript**, assurant la consommation asynchrone des flux de données via **RxJS**.
- Intégration et paramétrage de la carte interactive **Leaflet** (affichage dynamique des entités géographiques et gestion des interactions utilisateur).

---

## 🚀 Installation & Démarrage Rapide

### Prérequis
- **Java JDK 17+** et **Maven 3.8+**
- **Node.js 18+** et **Angular CLI** (`npm install -g @angular/cli`)

### 1. Lancer le Backend (Spring Boot)
```bash
cd backend
./mvnw spring-boot:run
# Ou sur Windows : mvnw.cmd spring-boot:run
```
*L'API REST démarre par défaut sur `http://localhost:8080`.*

### 2. Lancer le Frontend (Angular 17)
```bash
cd frontend
npm install
ng serve
```
*L'application web est accessible sur `http://localhost:4200`.*
