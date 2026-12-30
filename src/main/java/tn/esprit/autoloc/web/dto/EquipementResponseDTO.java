package tn.esprit.autoloc.web.dto;

import java.util.List;

public record EquipementResponseDTO(
        Long idEquipement,
        String libelle,
        List<Long> idVehicules
) {
}
