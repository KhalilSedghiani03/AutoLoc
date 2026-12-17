package tn.esprit.autoloc.web.dto;

import java.math.BigDecimal;

public record ChiffreAffairesParAgenceDTO(
        Long idAgence,
        String nom,
        BigDecimal chiffreAffaires
) {
}
