package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutReservation;
import tn.esprit.autoloc.domain.Vehicule;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface IVehiculeRepository
        extends JpaRepository<Vehicule, Long> {

    Optional<Vehicule> findByImmatriculation(String immatriculation);

    @Query("""
        SELECT v FROM Vehicule v
        WHERE v.agence.ville = :ville
          AND v.categorie = :categorie
          AND NOT EXISTS (
            SELECT r FROM Reservation r
            WHERE r.vehicule.idVehicule = v.idVehicule
              AND r.statut <> :statutAnnulee
              AND r.dateDebut <= :dateFin
              AND r.dateFin >= :dateDebut
          )
        """)
    List<Vehicule> findVehiculesDisponibles(
            @Param("ville") String ville,
            @Param("categorie") CategorieVehicule categorie,
            @Param("dateDebut") LocalDate dateDebut,
            @Param("dateFin") LocalDate dateFin,
            @Param("statutAnnulee") StatutReservation statutAnnulee
    );
}