package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.web.dto.ChiffreAffairesParAgenceDTO;

import java.math.BigDecimal;
import java.util.List;

public interface IAgenceRepository extends JpaRepository<Agence, Long> {

    List<Agence> findDistinctByVehiculesReservationsContratMontantTotalGreaterThan(BigDecimal montant);

    @Query("""
        SELECT new tn.esprit.autoloc.web.dto.ChiffreAffairesParAgenceDTO(
            a.idAgence, a.nom, SUM(c.montantTotal)
        )
        FROM Agence a
        JOIN a.vehicules v
        JOIN v.reservations r
        JOIN r.contrat c
        GROUP BY a.idAgence, a.nom
        """)
    List<ChiffreAffairesParAgenceDTO> findChiffreAffairesParAgence();
}