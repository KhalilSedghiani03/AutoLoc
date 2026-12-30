# AutoLoc

API REST de gestion de location de véhicules multi-agences (Architecture des SI, ESPRIT).

## Technologies

Java 17, Spring Boot, Spring Data JPA, Spring MVC, Spring AOP, Spring Scheduler, MySQL, Lombok, SpringDoc.

## Lancement

1. Démarrer MySQL sur le port 3307 (la base `autoloc_db` est créée automatiquement).
2. Lancer `sh mvnw spring-boot:run` (Windows : `.\mvnw.cmd spring-boot:run`).
3. Ouvrir http://localhost:8081/api/swagger-ui/index.html

## Architecture

- `domain` : entités JPA et énumérations
- `repository` : accès aux données
- `service` : logique métier et tâches planifiées
- `web` : contrôleurs, DTO, mappers et gestion des erreurs
- `aspect` : journalisation AOP

Notes : [docs/repository-notes.md](docs/repository-notes.md) et [docs/api-notes.md](docs/api-notes.md)
