package tn.esprit.autoloc.web.mapper;

import org.springframework.stereotype.Component;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.web.dto.EquipementRequestDTO;
import tn.esprit.autoloc.web.dto.EquipementResponseDTO;

import java.util.List;

@Component
public class EquipementMapper {

    public Equipement toEntity(EquipementRequestDTO dto) {
        Equipement equipement = new Equipement();
        equipement.setLibelle(dto.libelle());
        return equipement;
    }

    public EquipementResponseDTO toResponseDTO(Equipement equipement) {
        List<Long> idVehicules = equipement.getVehicules()
                .stream()
                .map(Vehicule::getIdVehicule)
                .toList();

        return new EquipementResponseDTO(
                equipement.getIdEquipement(),
                equipement.getLibelle(),
                idVehicules
        );
    }
}
