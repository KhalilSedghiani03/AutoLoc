# Notes Repository - Atelier 3

| Interface | Étend | Justification |
|---|---|---|
| IAgenceRepository | JpaRepository<Agence, Long> | requête dérivée et chiffre d'affaires en JPQL |
| IClientRepository | JpaRepository<Client, Long> | pagination utile au top 5 |
| IContratRepository | JpaRepository<Contrat, Long> | CRUD complet, findAll renvoie une List |
| IEmployeRepository | JpaRepository<Employe, Long> | CRUD et listes |
| IEquipementRepository | JpaRepository<Equipement, Long> | CRUD et listes |
| IMaintenanceRepository | JpaRepository<Maintenance, Long> | CRUD et listes |
| IPaiementRepository | JpaRepository<Paiement, Long> | lecture seule côté métier, écriture par cascade depuis Contrat |
| IReservationRepository | JpaRepository<Reservation, Long> | requêtes dérivées par dates et statut |
| IVehiculeRepository | JpaRepository<Vehicule, Long> | recherche de disponibilité en JPQL |

| Anomalie SonarQube for IDE | Règle / explication | Correction apportée |
|---|---|---|
| À COMPLÉTER | | |
| À COMPLÉTER | | |
| À COMPLÉTER | | |
