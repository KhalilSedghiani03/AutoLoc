package tn.esprit.autoloc.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.domain.Maintenance;
import tn.esprit.autoloc.domain.StatutReservation;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.repository.IEquipementRepository;
import tn.esprit.autoloc.repository.IMaintenanceRepository;
import tn.esprit.autoloc.repository.IVehiculeRepository;
import tn.esprit.autoloc.service.IVehiculeService;
import tn.esprit.autoloc.web.dto.VehiculeResponseDTO;
import tn.esprit.autoloc.web.mapper.VehiculeMapper;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class VehiculeService implements IVehiculeService {

    private final IVehiculeRepository vehiculeRepository;
    private final IEquipementRepository equipementRepository;
    private final IMaintenanceRepository maintenanceRepository;
    private final VehiculeMapper vehiculeMapper;

    @Override
    public Vehicule save(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule update(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule findById(Long id) {
        return vehiculeRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Vehicule", id)
                );
    }
    @Override
    public List<Vehicule> findAll() {
        return vehiculeRepository.findAll();
    }

    @Override
    public void deleteById(Long id) {
        vehiculeRepository.deleteById(id);
    }

    @Override
    public boolean existsById(Long id) {
        return vehiculeRepository.existsById(id);
    }

    @Override
    @Transactional
    public VehiculeResponseDTO affecterVehiculeAEquipement(
            Long idVehicule,
            Long idEquipement) {

        Vehicule vehicule = findById(idVehicule);

        Equipement equipement = equipementRepository.findById(idEquipement)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Equipement", idEquipement));

        equipement.setVehicule(vehicule);
        equipementRepository.save(equipement);

        return toDTO(vehicule);
    }

    @Override
    @Transactional
    public VehiculeResponseDTO affecterMaintenanceAvehicule(
            String description,
            String immatriculation) {

        Vehicule vehicule = vehiculeRepository
                .findByImmatriculation(immatriculation)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Véhicule introuvable : " + immatriculation));

        Maintenance maintenance = new Maintenance();
        maintenance.setDescription(description);
        maintenance.setVehicule(vehicule);

        maintenanceRepository.save(maintenance);

        return toDTO(vehicule);
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResponseDTO> findVehiculesDisponibles(
            String ville,
            CategorieVehicule categorie,
            LocalDate dateDebut,
            LocalDate dateFin) {

        if (dateDebut == null || dateFin == null) {
            throw new IllegalArgumentException("Les dates de début et de fin sont obligatoires");
        }
        if (dateFin.isBefore(dateDebut)) {
            throw new IllegalArgumentException("La date de fin ne peut pas être antérieure à la date de début");
        }

        List<Vehicule> vehicules = vehiculeRepository.findVehiculesDisponibles(
                ville, categorie, dateDebut, dateFin, StatutReservation.ANNULEE
        );

        return vehicules.stream().map(vehiculeMapper::toResponseDTO).toList();
    }

    private VehiculeResponseDTO toDTO(Vehicule vehicule) {
        return new VehiculeResponseDTO(
                vehicule.getIdVehicule(),
                vehicule.getImmatriculation(),
                vehicule.getMarque(),
                vehicule.getModele(),
                vehicule.getCategorie(),
                vehicule.getTarifJournalier(),
                vehicule.getStatut(),
                vehicule.getAgence() != null
                        ? vehicule.getAgence().getIdAgence()
                        : null
        );
    }
}