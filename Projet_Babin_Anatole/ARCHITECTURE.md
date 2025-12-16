# Architecture Hexagonale - Projet Banking

## Vue d'ensemble

Ce projet a été restructuré en **architecture hexagonale** (aussi appelée "Ports and Adapters" ou "Clean Architecture"). Cette architecture permet de séparer clairement les préoccupations métier des détails techniques.

## Structure du projet

```
com.example.projet_babin_anatole/
├── domain/                          # 🎯 CŒUR MÉTIER (aucune dépendance externe)
│   ├── model/                       # Entités du domaine (POJO purs)
│   │   ├── Account.java
│   │   ├── AccountCourant.java
│   │   ├── AccountEpargne.java
│   │   ├── Client.java
│   │   ├── Advisor.java
│   │   ├── Agency.java
│   │   ├── Boss.java
│   │   ├── BankCard.java
│   │   └── CardType.java
│   ├── port/
│   │   ├── in/                      # Ports d'entrée (Use Cases)
│   │   │   ├── AccountUseCase.java
│   │   │   ├── ClientUseCase.java
│   │   │   ├── AdvisorUseCase.java
│   │   │   ├── AgencyUseCase.java
│   │   │   └── BankCardUseCase.java
│   │   └── out/                     # Ports de sortie (Repositories)
│   │       ├── AccountRepositoryPort.java
│   │       ├── ClientRepositoryPort.java
│   │       ├── AdvisorRepositoryPort.java
│   │       ├── AgencyRepositoryPort.java
│   │       └── BankCardRepositoryPort.java
│   └── exception/                   # Exceptions métier
│       ├── EntityNotFoundException.java
│       ├── BusinessRuleException.java
│       └── InsufficientBalanceException.java
│
├── application/                     # 📋 COUCHE APPLICATION (orchestration)
│   └── service/                     # Implémentation des Use Cases
│       ├── AccountApplicationService.java
│       ├── ClientApplicationService.java
│       ├── AdvisorApplicationService.java
│       ├── AgencyApplicationService.java
│       └── BankCardApplicationService.java
│
└── infrastructure/                  # 🔧 COUCHE INFRASTRUCTURE (détails techniques)
    ├── adapter/
    │   ├── in/
    │   │   └── rest/               # Adapters REST (Controllers)
    │   │       ├── AccountRestController.java
    │   │       ├── ClientRestController.java
    │   │       ├── AdvisorRestController.java
    │   │       ├── AgencyRestController.java
    │   │       ├── BankCardRestController.java
    │   │       ├── dto/            # Data Transfer Objects
    │   │       └── mapper/         # Mappers Domain <-> DTO
    │   └── out/
    │       └── persistence/        # Adapters Persistance
    │           ├── entity/         # Entités JPA
    │           ├── repository/     # JPA Repositories
    │           ├── mapper/         # Mappers Domain <-> JPA Entity
    │           └── *PersistenceAdapter.java
    ├── config/                     # Configuration Spring
    │   ├── OpenApiConfig.java
    │   └── GlobalExceptionHandler.java
    └── aspect/                     # Aspects AOP
        └── TransferLoggingAspect.java
```

## Principes de l'Architecture Hexagonale

### 1. Le Domaine (Domain)
- **Pur et indépendant** : Aucune annotation Spring, JPA, ou autre framework
- Contient la **logique métier** et les **règles de gestion**
- Les entités sont des POJO simples

### 2. Les Ports
- **Ports d'entrée (in)** : Interfaces définissant les cas d'utilisation disponibles
- **Ports de sortie (out)** : Interfaces définissant les besoins en persistance/services externes

### 3. La Couche Application
- Implémente les **ports d'entrée**
- Orchestre les appels entre le domaine et les ports de sortie
- Gère les **transactions**

### 4. La Couche Infrastructure
- **Adapters d'entrée** : REST Controllers qui appellent les Use Cases
- **Adapters de sortie** : Implémentations JPA qui satisfont les Repository Ports
- Configuration Spring et aspects transverses

## Avantages

✅ **Testabilité** : Le domaine peut être testé sans infrastructure  
✅ **Maintenabilité** : Séparation claire des responsabilités  
✅ **Flexibilité** : Facile de changer de base de données ou d'API  
✅ **Compréhensibilité** : Architecture explicite et bien structurée  

## Migration depuis l'ancienne architecture

Les anciens fichiers dans les packages suivants peuvent être supprimés :
- `entity/` → Remplacé par `domain/model/` et `infrastructure/adapter/out/persistence/entity/`
- `repository/` → Remplacé par `infrastructure/adapter/out/persistence/repository/`
- `service/` → Remplacé par `application/service/`
- `controller/` → Remplacé par `infrastructure/adapter/in/rest/`
- `swagger/` → Remplacé par `infrastructure/config/OpenApiConfig.java`
- `aop/` → Remplacé par `infrastructure/aspect/`

## Endpoints API

Les endpoints REST restent inchangés :
- `POST /accounts/courant` - Créer un compte courant
- `POST /accounts/epargne` - Créer un compte épargne
- `GET /accounts` - Lister tous les comptes
- `POST /accounts/payment` - Effectuer un virement
- `GET /accounts/audit` - Audit des comptes dangereux
- `POST /clients` - Créer un client
- `GET /clients` - Lister les clients
- `GET /clients/{id}` - Récupérer un client
- `PUT /clients/{id}` - Modifier un client
- `DELETE /clients/{id}` - Supprimer un client
- `PUT /clients/{clientId}/affect/{advisorId}` - Affecter un conseiller
- `POST /advisor` - Créer un conseiller
- `GET /advisor` - Lister les conseillers
- `POST /agencies` - Créer une agence
- `GET /agencies` - Lister les agences
- `POST /cards` - Attribuer une carte
- `GET /cards` - Lister les cartes
