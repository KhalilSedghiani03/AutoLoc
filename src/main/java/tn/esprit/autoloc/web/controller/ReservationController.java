package tn.esprit.autoloc.web.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.service.IReservationService;
import tn.esprit.autoloc.web.dto.ReservationRequestDTO;
import tn.esprit.autoloc.web.dto.ReservationResponseDTO;
import tn.esprit.autoloc.web.mapper.ReservationMapper;
import tn.esprit.autoloc.web.dto.ReservationWithContratRequestDTO;


import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/reservations")
@RequiredArgsConstructor
public class ReservationController {
    private final IReservationService reservationService;
    private final ReservationMapper reservationMapper;

    @GetMapping
    public List<ReservationResponseDTO> findAll() {
        return reservationService.findAll().stream().map(reservationMapper::toResponseDTO).toList();
    }

    @GetMapping("/client/{idClient}/vehicule/{idVehicule}")
    public List<ReservationResponseDTO> findByClientAndVehiculeAndDateFinBetween(
            @PathVariable Long idClient,
            @PathVariable Long idVehicule,
            @RequestParam LocalDate dateDebut,
            @RequestParam LocalDate dateFin
    ) {
        return reservationService.findByClientAndVehiculeAndDateFinBetweenOrderByDateFinDesc(
                idClient, idVehicule, dateDebut, dateFin
        ).stream().map(reservationMapper::toResponseDTO).toList();
    }

    @GetMapping("/{id}")
    public ReservationResponseDTO findById(@PathVariable Long id) {
        return reservationMapper.toResponseDTO(reservationService.findById(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ReservationResponseDTO create(@Valid @RequestBody ReservationRequestDTO dto) {
        Reservation r = reservationMapper.toEntity(dto);
        return reservationMapper.toResponseDTO(reservationService.create(r));
    }

    @PostMapping("/avec-contrat")
    @ResponseStatus(HttpStatus.CREATED)
    public ReservationResponseDTO createAvecContrat(
            @RequestBody ReservationWithContratRequestDTO dto) {
        return reservationService.creerReservationEtContratAssocie(dto);
    }

    @PutMapping("/{id}")
    public ReservationResponseDTO update(@PathVariable Long id, @Valid @RequestBody ReservationRequestDTO dto) {
        Reservation r = reservationMapper.toEntity(dto);
        return reservationMapper.toResponseDTO(reservationService.update(id, r));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Long id) {
        reservationService.deleteById(id);
    }
}
