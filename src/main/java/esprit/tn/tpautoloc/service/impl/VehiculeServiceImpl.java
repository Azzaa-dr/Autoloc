package esprit.tn.tpautoloc.service.impl;

import java.time.LocalDate;

import java.util.List;
import java.math.BigDecimal;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import esprit.tn.tpautoloc.domain.Vehicule;
import esprit.tn.tpautoloc.domain.Agence;
import esprit.tn.tpautoloc.domain.enums.StatutVehicule;
import esprit.tn.tpautoloc.domain.enums.CategorieVehicule;
import esprit.tn.tpautoloc.exception.ResourceNotFoundException;
import esprit.tn.tpautoloc.repository.IVehiculeRepository;
import esprit.tn.tpautoloc.repository.IAgenceRepository;
import esprit.tn.tpautoloc.service.IVehiculeService;
import esprit.tn.tpautoloc.web.dto.VehiculeDTO;
import esprit.tn.tpautoloc.web.mapper.VehiculeMapper;

/**
 * VehiculeServiceImpl - Service pour gérer les véhicules
 * REFACTORISÉ pour DTOs avec MapStruct
 * Inclut les opérations d'affectation/désaffectation à une agence
 */
@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class VehiculeServiceImpl implements IVehiculeService {

    private final IVehiculeRepository vehiculeRepository;
    private final IAgenceRepository agenceRepository;
    private final VehiculeMapper vehiculeMapper;

    @Override
    public VehiculeDTO create(VehiculeDTO vehiculeDTO) {
        // Convertir DTO en entité
        Vehicule vehicule = vehiculeMapper.toEntity(vehiculeDTO);

        // Valider
        if (vehicule.getIdVehicule() != null) {
            throw new IllegalArgumentException(
                    "Un nouveau véhicule ne doit pas avoir d'identifiant");
        }
        if (vehicule.getTarifJournalier() != null && vehicule.getTarifJournalier().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                    "Le tarif journalier ne peut pas être négatif");
        }

        // Sauvegarder et convertir en DTO
        Vehicule saved = vehiculeRepository.save(vehicule);
        return vehiculeMapper.toDTO(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public VehiculeDTO findById(Long id) {
        Vehicule vehicule = vehiculeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicule", id));
        return vehiculeMapper.toDTO(vehicule);
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeDTO> findAll() {
        return vehiculeRepository.findAll()
                .stream()
                .map(vehiculeMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public VehiculeDTO update(Long id, VehiculeDTO vehiculeDTO) {
        Vehicule existant = vehiculeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicule", id));

        if (vehiculeDTO.getTarifJournalier() != null) {
            if (vehiculeDTO.getTarifJournalier().compareTo(BigDecimal.ZERO) < 0) {
                throw new IllegalArgumentException(
                        "Le tarif journalier ne peut pas être négatif");
            }
            existant.setTarifJournalier(vehiculeDTO.getTarifJournalier());
        }
        if (vehiculeDTO.getMarque() != null) {
            existant.setMarque(vehiculeDTO.getMarque());
        }
        if (vehiculeDTO.getModele() != null) {
            existant.setModele(vehiculeDTO.getModele());
        }
        if (vehiculeDTO.getCategorie() != null) {
            existant.setCategorie(vehiculeDTO.getCategorie());
        }
        if (vehiculeDTO.getStatut() != null) {
            existant.setStatut(vehiculeDTO.getStatut());
        }

        Vehicule updated = vehiculeRepository.save(existant);
        return vehiculeMapper.toDTO(updated);
    }

    @Override
    public void deleteById(Long id) {
        if (!vehiculeRepository.existsById(id)) {
            throw new ResourceNotFoundException("Vehicule", id);
        }
        vehiculeRepository.deleteById(id);
    }

    /**
     * 1.2 Affecter un véhicule à une agence
     * @param vehiculeId l'ID du véhicule
     * @param agenceId l'ID de l'agence
     * @return le véhicule modifié (DTO)
     */
    @Override
    @Transactional
    public VehiculeDTO affecterVehiculeAAgence(Long vehiculeId, Long agenceId) {
        // Étape 1: Récupérer le véhicule
        Vehicule vehicule = vehiculeRepository.findById(vehiculeId)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicule introuvable", vehiculeId));

        // Étape 2: Récupérer l'agence
        Agence agence = agenceRepository.findById(agenceId)
                .orElseThrow(() -> new ResourceNotFoundException("Agence introuvable", agenceId));

        // Étape 3: Vérifier que le véhicule n'a pas déjà une agence
        if (vehicule.getAgence() != null && vehicule.getAgence().getIdAgence().equals(agenceId)) {
            throw new IllegalArgumentException(
                    "Le véhicule est déjà affecté à cette agence");
        }

        // Étape 4: Affecter l'agence au véhicule
        vehicule.setAgence(agence);

        // Étape 5: Enregistrer le véhicule et retourner DTO
        Vehicule saved = vehiculeRepository.save(vehicule);
        
        log.info("Véhicule {} affecté à l'agence {}", vehiculeId, agenceId);
        return vehiculeMapper.toDTO(saved);
    }

    /**
     * 1.3 Désaffecter un véhicule d'une agence
     * @param vehiculeId l'ID du véhicule
     * @return le véhicule modifié (agence = null) - DTO
     */
    @Override
    @Transactional
    public VehiculeDTO desaffecterVehiculeDeAgence(Long vehiculeId) {
        // Étape 1: Récupérer le véhicule
        Vehicule vehicule = vehiculeRepository.findById(vehiculeId)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicule introuvable", vehiculeId));

        // Étape 2: Vérifier qu'il a une agence
        if (vehicule.getAgence() == null) {
            throw new IllegalArgumentException(
                    "Le véhicule n'est pas affecté à une agence");
        }

        // Étape 3: Mettre la relation à null
        vehicule.setAgence(null);

        // Étape 4: Enregistrer le véhicule et retourner DTO
        Vehicule saved = vehiculeRepository.save(vehicule);
        
        log.info("Véhicule {} désaffecté de son agence", vehiculeId);
        return vehiculeMapper.toDTO(saved);
    }

    // ====== RECHERCHE 1.1 : Méthodes pour les requêtes avancées ======

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeDTO> findByAgenceVille(String ville) {
        List<Vehicule> vehicules = vehiculeRepository.findByAgenceVille(ville);
        return vehicules.stream()
                .map(vehiculeMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeDTO> findByStatutAndAgenceId(StatutVehicule statut, Long agenceId) {
        List<Vehicule> vehicules = vehiculeRepository.findByStatutAndAgenceIdAgence(statut, agenceId);
        return vehicules.stream()
                .map(vehiculeMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public Page<VehiculeDTO> findByStatut(StatutVehicule statut, Pageable pageable) {
        Page<Vehicule> vehicules = vehiculeRepository.findByStatut(statut, pageable);
        return vehicules.map(vehiculeMapper::toDTO);
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeDTO> findByAgenceVilleAndCategorie(String ville, CategorieVehicule categorie) {
        List<Vehicule> vehicules = vehiculeRepository.findByAgenceVilleAndCategorie(ville, categorie);
        return vehicules.stream()
                .map(vehiculeMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsByIdAndStatut(Long vehiculeId, StatutVehicule statut) {
        return vehiculeRepository.existsByIdVehiculeAndStatut(vehiculeId, statut);
    }

    @Override
    @Transactional(readOnly = true)
    public long countByStatut(StatutVehicule statut) {
        return vehiculeRepository.countByStatut(statut);
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeDTO> findByTarifJournalierLessThan(BigDecimal tarif) {
        List<Vehicule> vehicules = vehiculeRepository.findByTarifJournalierLessThan(tarif);
        return vehicules.stream()
                .map(vehiculeMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeDTO> findByTarifJournalierGreaterThan(BigDecimal tarif) {
        List<Vehicule> vehicules = vehiculeRepository.findByTarifJournalierGreaterThan(tarif);
        return vehicules.stream()
                .map(vehiculeMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeDTO> findAllByOrderByTarifJournalierAsc() {
        List<Vehicule> vehicules = vehiculeRepository.findAllByOrderByTarifJournalierAsc();
        return vehicules.stream()
                .map(vehiculeMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeDTO> rechercherVehiculesDisponibles(String ville, CategorieVehicule categorie,
                                                            LocalDate dateDebut, LocalDate dateFin) {
        return vehiculeRepository.rechercherVehiculesDisponibles(ville, categorie, dateDebut, dateFin)
                .stream()
                .map(vehiculeMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeDTO> trouverVehiculesAReleaser(LocalDate aujourdhui) {
        return vehiculeRepository.trouverVehiculesAReleaser(aujourdhui)
                .stream()
                .map(vehiculeMapper::toDTO)
                .collect(Collectors.toList());
    }
}
