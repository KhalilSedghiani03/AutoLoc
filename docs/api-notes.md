# Notes API - Atelier 5

## A. Endpoints

| Contrôleur | Verbe et route | Service appelé | Succès | Erreurs |
|---|---|---|---|---|
| AgenceController | GET /api/agences | IAgenceService.findAll | 200 | - |
| AgenceController | GET /api/agences/contrats/montant-superieur | IAgenceService.findByContratsMontantTotalGreaterThan | 200 | 400 |
| AgenceController | GET /api/agences/chiffre-affaires | IAgenceService.findChiffreAffairesParAgence | 200 | - |
| AgenceController | GET /api/agences/{id} | IAgenceService.findById | 200 | 404 |
| AgenceController | POST /api/agences | IAgenceService.create | 201 | 400 |
| AgenceController | PUT /api/agences/{id} | IAgenceService.update | 200 | 400, 404 |
| AgenceController | DELETE /api/agences/{id} | IAgenceService.deleteById | 204 | 404 |
| ClientController | GET /api/clients | IClientService.findAll | 200 | - |
| ClientController | GET /api/clients/top-reservations | IClientService.findTopClientsParReservations | 200 | - |
| ClientController | GET /api/clients/{id} | IClientService.findById | 200 | 404 |
| ClientController | POST /api/clients | IClientService.create | 201 | 400 |
| ClientController | PUT /api/clients/{id} | IClientService.update | 200 | 400, 404 |
| ClientController | DELETE /api/clients/{id} | IClientService.deleteById | 204 | 404 |
| ContratController | GET /api/contrats | IContratService.findAll | 200 | - |
| ContratController | GET /api/contrats/client/{nom}/{prenom} | IContratService.findByClientNomAndPrenom | 200 | - |
| ContratController | GET /api/contrats/echeance | IContratService.findContratsEcheanceDansNHeures | 200 | 400 |
| ContratController | GET /api/contrats/{id} | IContratService.findById | 200 | 404 |
| ContratController | POST /api/contrats | IContratService.create | 201 | 400 |
| ContratController | PUT /api/contrats/{id} | IContratService.update | 200 | 400, 404 |
| ContratController | DELETE /api/contrats/{id} | IContratService.deleteById | 204 | 404 |
| ContratController | POST /api/contrats/affecter-reservation | IContratService.affecterContratAReservation | 201 | 400 |
| EmployeController | GET /api/employes | IEmployeService.findAll | 200 | - |
| EmployeController | GET /api/employes/{id} | IEmployeService.findById | 200 | 404 |
| EmployeController | POST /api/employes | IEmployeService.create | 201 | 400 |
| EmployeController | PUT /api/employes/{id} | IEmployeService.update | 200 | 400, 404 |
| EmployeController | DELETE /api/employes/{id} | IEmployeService.deleteById | 204 | 404 |
| EquipementController | GET /api/equipements | IEquipementService.findAll | 200 | - |
| EquipementController | GET /api/equipements/{id} | IEquipementService.findById | 200 | 404 |
| EquipementController | POST /api/equipements | IEquipementService.create | 201 | 400 |
| EquipementController | PUT /api/equipements/{id} | IEquipementService.update | 200 | 400, 404 |
| EquipementController | DELETE /api/equipements/{id} | IEquipementService.deleteById | 204 | 404 |
| MaintenanceController | GET /api/maintenances | IMaintenanceService.findAll | 200 | - |
| MaintenanceController | GET /api/maintenances/{id} | IMaintenanceService.findById | 200 | 404 |
| MaintenanceController | POST /api/maintenances | IMaintenanceService.create | 201 | 400 |
| MaintenanceController | PUT /api/maintenances/{id} | IMaintenanceService.update | 200 | 400, 404 |
| MaintenanceController | DELETE /api/maintenances/{id} | IMaintenanceService.deleteById | 204 | 404 |
| PaiementController | GET /api/paiements | IPaiementService.findAll | 200 | - |
| PaiementController | GET /api/paiements/{id} | IPaiementService.findById | 200 | 404 |
| ReservationController | GET /api/reservations | IReservationService.findAll | 200 | - |
| ReservationController | GET /api/reservations/client/{idClient}/vehicule/{idVehicule} | IReservationService.findByClientAndVehiculeAndDateFinBetweenOrderByDateFinDesc | 200 | 400 |
| ReservationController | GET /api/reservations/{id} | IReservationService.findById | 200 | 404 |
| ReservationController | POST /api/reservations | IReservationService.create | 201 | 400 |
| ReservationController | PUT /api/reservations/{id} | IReservationService.update | 200 | 400, 404 |
| ReservationController | DELETE /api/reservations/{id} | IReservationService.deleteById | 204 | 404 |
| ReservationController | POST /api/reservations/avec-contrat | IReservationService.creerReservationEtContratAssocie | 201 | 400, 404 |
| ReservationController | PUT /api/reservations/{idReservation}/client | IReservationService.affecterReservationAClient | 200 | 400, 404 |
| VehiculeController | GET /api/vehicules | IVehiculeService.findAll | 200 | - |
| VehiculeController | GET /api/vehicules/disponibles | IVehiculeService.findVehiculesDisponibles | 200 | 400 |
| VehiculeController | GET /api/vehicules/{id} | IVehiculeService.findById | 200 | 404 |
| VehiculeController | POST /api/vehicules | IVehiculeService.save | 201 | 400 |
| VehiculeController | PUT /api/vehicules/{id} | IVehiculeService.update | 200 | 400, 404 |
| VehiculeController | DELETE /api/vehicules/{id} | IVehiculeService.deleteById | 204 | 404 |
| VehiculeController | PUT /api/vehicules/{idVehicule}/equipements/{idEquipement} | IVehiculeService.affecterVehiculeAEquipement | 200 | 404 |
| VehiculeController | POST /api/vehicules/maintenances | IVehiculeService.affecterMaintenanceAvehicule | 201 | 400 |

`/paiements` est en lecture seule : un POST, PUT ou DELETE renvoie 405.

## B. Annotations Jackson

Depuis l'Atelier 6, les contrôleurs renvoient des DTO et non des entités. Jackson ne parcourt donc plus les associations bidirectionnelles, et aucune annotation n'est nécessaire sur les entités.

- `@JsonManagedReference` / `@JsonBackReference` : pour une composition. L'enfant est écrit dans le JSON du parent, le lien retour est ignoré, et il est rétabli à la lecture.
- `@JsonIgnore` : la propriété est ignorée à l'écriture comme à la lecture.

## C. Postman et Swagger

- Postman : rejouer des requêtes et vérifier les réponses avec des tests.
- Swagger UI : documentation générée à partir du code, avec essai direct des endpoints.
- Exemple rencontré : À COMPLÉTER

## D. Anomalies SonarQube for IDE

| Anomalie | Règle / explication | Correction |
|---|---|---|
| À COMPLÉTER | | |
| À COMPLÉTER | | |

## E. Questions

1. Le `DispatcherServlet` reçoit toutes les requêtes. Il interroge les `HandlerMapping`, qui associent verbe et URL à une méthode de contrôleur.
2. `ContratController` dépend de `IContratService` pour rester découplé : l'implémentation peut changer sans le modifier. Il n'appelle pas le repository, car les règles métier sont dans le service.
3. 201 signale une création, 204 un succès sans corps. Une ressource absente donne 404 car le serveur fonctionne : 500 indiquerait une panne.
4. Un paiement n'existe qu'à travers son contrat (composition). Un POST sur `/api/paiements` renvoie 405.
5. Exposer les entités couple l'API à la base, montre des champs internes et peut créer des boucles JSON. `Contrat.paiements` est une composition, créée dans le JSON du contrat (`@JsonManagedReference`). `Agence.vehicules` est une liste inverse, à ignorer (`@JsonIgnore`).
