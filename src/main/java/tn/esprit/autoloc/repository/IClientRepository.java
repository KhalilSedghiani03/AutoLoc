package tn.esprit.autoloc.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.web.dto.TopClientParReservationsDTO;

import java.util.Optional;

public interface IClientRepository extends JpaRepository<Client, Long> {

    Optional<Client> findByNomAndPrenom(String nom, String prenom);

    @Query("""
        SELECT new tn.esprit.autoloc.web.dto.TopClientParReservationsDTO(
            c.idClient, c.nom, c.prenom, COUNT(r)
        )
        FROM Client c
        JOIN c.reservations r
        GROUP BY c.idClient, c.nom, c.prenom
        ORDER BY COUNT(r) DESC
        """)
    Page<TopClientParReservationsDTO> findTopClientsParReservations(Pageable pageable);

}