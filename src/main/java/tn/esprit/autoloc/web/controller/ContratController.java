package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.service.IContratService;
import tn.esprit.autoloc.web.dto.ContratRequestDTO;
import tn.esprit.autoloc.web.dto.ContratResponseDTO;
import tn.esprit.autoloc.web.mapper.ContratMapper;

import java.time.LocalDate;
import java.util.List;

@Tag(name = "Contrats", description = "Gestion des contrats de location")
@RestController
@RequestMapping("/contrats")
@RequiredArgsConstructor
public class ContratController {

    private final IContratService contratService;
    private final ContratMapper contratMapper;

    @Operation(summary = "Lister les contrats")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Liste récupérée")
    })
    @GetMapping
    public List<ContratResponseDTO> findAll() {
        return contratService.findAll()
                .stream()
                .map(contratMapper::toResponseDTO)
                .toList();
    }

    @Operation(summary = "Contrats d'un client par nom et prénom")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Liste récupérée")
    })
    @GetMapping("/client/{nom}/{prenom}")
    public List<ContratResponseDTO> findByClientNomAndPrenom(
            @PathVariable String nom,
            @PathVariable String prenom
    ) {
        return contratService.findByClientNomAndPrenom(nom, prenom)
                .stream()
                .map(contratMapper::toResponseDTO)
                .toList();
    }

    @Operation(summary = "Contrats arrivant à échéance sous N heures")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Liste récupérée"),
            @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    @GetMapping("/echeance")
    public List<ContratResponseDTO> findContratsEcheanceDansNHeures(
            @RequestParam int heures
    ) {
        return contratService.findContratsEcheanceDansNHeures(heures);
    }

    @Operation(summary = "Consulter un contrat")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Contrat trouvé"),
            @ApiResponse(responseCode = "404", description = "Contrat introuvable")
    })
    @GetMapping("/{id}")
    public ContratResponseDTO findById(@PathVariable Long id) {
        Contrat contrat = contratService.findById(id);
        return contratMapper.toResponseDTO(contrat);
    }

    @Operation(summary = "Créer un contrat")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Création réussie"),
            @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ContratResponseDTO create(
            @Valid @RequestBody ContratRequestDTO dto) {

        Contrat contrat = contratMapper.toEntity(dto);
        Contrat created = contratService.create(contrat);

        return contratMapper.toResponseDTO(created);
    }

    @Operation(summary = "Modifier un contrat")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Modification réussie"),
            @ApiResponse(responseCode = "400", description = "Données invalides"),
            @ApiResponse(responseCode = "404", description = "Contrat introuvable")
    })
    @PutMapping("/{id}")
    public ContratResponseDTO update(
            @PathVariable Long id,
            @Valid @RequestBody ContratRequestDTO dto) {

        Contrat contrat = contratMapper.toEntity(dto);
        Contrat updated = contratService.update(id, contrat);

        return contratMapper.toResponseDTO(updated);
    }

    @Operation(summary = "Supprimer un contrat")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Suppression réussie"),
            @ApiResponse(responseCode = "404", description = "Contrat introuvable")
    })
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Long id) {
        contratService.deleteById(id);
    }

    @Operation(summary = "Créer un contrat pour une réservation existante")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Contrat créé"),
            @ApiResponse(responseCode = "400", description = "Réservation introuvable ou contrat déjà existant")
    })
    @PostMapping("/affecter-reservation")
    @ResponseStatus(HttpStatus.CREATED)
    public ContratResponseDTO affecterAReservation(
            @RequestParam LocalDate dateSignature,
            @RequestParam LocalDate dateDebut,
            @RequestParam LocalDate dateFin) {
        return contratService.affecterContratAReservation(dateSignature, dateDebut, dateFin);
    }
}
