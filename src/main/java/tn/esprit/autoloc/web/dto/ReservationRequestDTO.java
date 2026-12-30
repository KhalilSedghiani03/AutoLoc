package tn.esprit.autoloc.web.dto;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record ReservationRequestDTO(
        @NotNull(message = "La date de début est obligatoire")
        LocalDate dateDebut,

        LocalDate dateFin,

        tn.esprit.autoloc.domain.StatutReservation statut,

        Long idVehicule,

        Long idClient
) {
}
