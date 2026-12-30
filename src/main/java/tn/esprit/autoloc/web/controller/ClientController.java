package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.service.IClientService;
import tn.esprit.autoloc.web.dto.ClientRequestDTO;
import tn.esprit.autoloc.web.dto.ClientResponseDTO;
import tn.esprit.autoloc.web.dto.TopClientParReservationsDTO;
import tn.esprit.autoloc.web.mapper.ClientMapper;

import java.util.List;

@Tag(name = "Clients", description = "Gestion des clients")
@RestController
@RequestMapping("/clients")
@RequiredArgsConstructor
public class ClientController {
    private final IClientService clientService;
    private final ClientMapper clientMapper;

    @Operation(summary = "Lister les clients")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Liste récupérée")
    })
    @GetMapping
    public List<ClientResponseDTO> findAll() {
        return clientService.findAll().stream().map(clientMapper::toResponseDTO).toList();
    }

    @Operation(summary = "Top 5 des clients par nombre de réservations")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Liste récupérée")
    })
    @GetMapping("/top-reservations")
    public List<TopClientParReservationsDTO> findTopClientsParReservations() {
        return clientService.findTopClientsParReservations();
    }

    @Operation(summary = "Consulter un client")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Client trouvé"),
            @ApiResponse(responseCode = "404", description = "Client introuvable")
    })
    @GetMapping("/{id}")
    public ClientResponseDTO findById(@PathVariable Long id) {
        return clientMapper.toResponseDTO(clientService.findById(id));
    }

    @Operation(summary = "Créer un client")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Création réussie"),
            @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ClientResponseDTO create(@Valid @RequestBody ClientRequestDTO dto) {
        Client c = clientMapper.toEntity(dto);
        return clientMapper.toResponseDTO(clientService.create(c));
    }

    @Operation(summary = "Modifier un client")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Modification réussie"),
            @ApiResponse(responseCode = "400", description = "Données invalides"),
            @ApiResponse(responseCode = "404", description = "Client introuvable")
    })
    @PutMapping("/{id}")
    public ClientResponseDTO update(@PathVariable Long id, @Valid @RequestBody ClientRequestDTO dto) {
        Client c = clientMapper.toEntity(dto);
        return clientMapper.toResponseDTO(clientService.update(id, c));
    }

    @Operation(summary = "Supprimer un client")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Suppression réussie"),
            @ApiResponse(responseCode = "404", description = "Client introuvable")
    })
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Long id) {
        clientService.deleteById(id);
    }
}
