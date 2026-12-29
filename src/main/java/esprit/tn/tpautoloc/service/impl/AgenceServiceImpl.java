package esprit.tn.tpautoloc.service.impl;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import esprit.tn.tpautoloc.domain.Agence;
import esprit.tn.tpautoloc.exception.ResourceNotFoundException;
import esprit.tn.tpautoloc.repository.IAgenceRepository;
import esprit.tn.tpautoloc.service.IAgenceService;
import esprit.tn.tpautoloc.web.dto.AgenceDTO;
import esprit.tn.tpautoloc.web.mapper.AgenceMapper;

/**
 * AgenceServiceImpl - Service pour gérer les agences
 * Retourne des DTOs au lieu d'entités JPA
 * 
 * 3.1 Les méthodes exposées retournent des DTO
 * 3.2 Injecter le mapper et convertir les résultats
 */
@Service
@RequiredArgsConstructor
@Transactional
public class AgenceServiceImpl implements IAgenceService {

    private final IAgenceRepository agenceRepository;
    private final AgenceMapper agenceMapper;

    @Override
    public AgenceDTO create(AgenceDTO agenceDTO) {
        // Refuser la création ou la modification si un attribut obligatoire de l'agence (ex. nom) est vide.
        if (agenceDTO.getIdAgence() != null) {
            throw new IllegalArgumentException(
                    "Une nouvelle agence ne doit pas avoir d'identifiant");
        }
        if (agenceDTO.getNom() == null || agenceDTO.getNom().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Le nom de l'agence est obligatoire");
        }
        
        // Convertir DTO en entité, sauvegarder l'entité
        Agence agence = agenceMapper.toEntity(agenceDTO);
        Agence saved = agenceRepository.save(agence);
        
        // Convertir en DTO et retourner
        return agenceMapper.toDTO(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public AgenceDTO findById(Long id) {
        Agence agence = agenceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Agence", id));
        
        // Convertir en DTO et retourner
        return agenceMapper.toDTO(agence);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AgenceDTO> findAll() {
        // Récupérer toutes les agences et convertir en DTOs
        return agenceRepository.findAll()
                .stream()
                .map(agenceMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public AgenceDTO update(Long id, AgenceDTO agenceDTO) {
        Agence existant = agenceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Agence", id));
        
        if (agenceDTO.getNom() != null && !agenceDTO.getNom().trim().isEmpty()) {
            existant.setNom(agenceDTO.getNom());
        }
        if (agenceDTO.getVille() != null) {
            existant.setVille(agenceDTO.getVille());
        }
        if (agenceDTO.getAdresse() != null) {
            existant.setAdresse(agenceDTO.getAdresse());
        }
        if (agenceDTO.getTelephone() != null) {
            existant.setTelephone(agenceDTO.getTelephone());
        }
        
        // Sauvegarder et convertir en DTO
        Agence updated = agenceRepository.save(existant);
        return agenceMapper.toDTO(updated);
    }

    @Override
    public void deleteById(Long id) {
        if (!agenceRepository.existsById(id)) {
            throw new ResourceNotFoundException("Agence", id);
        }
        agenceRepository.deleteById(id);
    }

    @Override
    public AgenceDTO desaffecter(Long id) {
        Agence agence = agenceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Agence", id));
        
        // Enlever tous les employés et véhicules
        agence.getEmployes().clear();
        agence.getVehicules().clear();
        
        // Sauvegarder et convertir en DTO
        Agence updated = agenceRepository.save(agence);
        return agenceMapper.toDTO(updated);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<AgenceDTO> findByVille(String ville) {
        return agenceRepository.findByVille(ville).map(agenceMapper::toDTO);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<AgenceDTO> findByNomContaining(String nom) {
        return agenceRepository.findByNomContaining(nom).map(agenceMapper::toDTO);
    }
}
