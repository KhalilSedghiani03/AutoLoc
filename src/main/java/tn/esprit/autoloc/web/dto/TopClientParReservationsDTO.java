package tn.esprit.autoloc.web.dto;

public record TopClientParReservationsDTO(
        Long idClient,
        String nom,
        String prenom,
        Long nombreReservations
) {}
