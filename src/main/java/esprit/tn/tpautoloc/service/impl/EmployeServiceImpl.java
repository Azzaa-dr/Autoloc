package esprit.tn.tpautoloc.service.impl;

import java.util.List;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import esprit.tn.tpautoloc.domain.Employe;
import esprit.tn.tpautoloc.domain.Agence;
import esprit.tn.tpautoloc.domain.enums.RoleEmploye;
import esprit.tn.tpautoloc.exception.ResourceNotFoundException;
import esprit.tn.tpautoloc.repository.IEmployeRepository;
import esprit.tn.tpautoloc.repository.IAgenceRepository;
import esprit.tn.tpautoloc.service.IEmployeService;
import esprit.tn.tpautoloc.web.dto.EmployeDTO;
import esprit.tn.tpautoloc.web.mapper.EmployeMapper;

/**
 * EmployeServiceImpl - Service pour gérer les employés
 * Inclut les opérations d'affectation/désaffectation à une agence
 */
@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class EmployeServiceImpl implements IEmployeService {

    private final IEmployeRepository employeRepository;
    private final IAgenceRepository agenceRepository;
    private final EmployeMapper employeMapper;

    @Override
    public EmployeDTO create(EmployeDTO employeDTO) {
        // Refuser un employé dont un attribut obligatoire (ex. nom, poste) est vide.
        if (employeDTO.getIdEmploye() != null) {
            throw new IllegalArgumentException(
                    "Un nouvel employé ne doit pas avoir d'identifiant");
        }
        if (employeDTO.getNom() == null || employeDTO.getNom().trim().isEmpty() ||
                employeDTO.getPrenom() == null || employeDTO.getPrenom().trim().isEmpty() ||
                employeDTO.getRole() == null) {
            throw new IllegalArgumentException(
                    "Le nom, prénom et rôle de l'employé sont obligatoires");
        }
        Employe employe = employeMapper.toEntity(employeDTO);
        Employe savedEmploye = employeRepository.save(employe);
        return employeMapper.toDTO(savedEmploye);
    }

    @Override
    @Transactional(readOnly = true)
    public EmployeDTO findById(Long id) {
        Employe employe = employeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employe", id));
        return employeMapper.toDTO(employe);
    }

    @Override
    @Transactional(readOnly = true)
    public List<EmployeDTO> findAll() {
        List<Employe> employes = employeRepository.findAll();
        return employeMapper.toDTOList(employes);
    }

    @Override
    public EmployeDTO update(Long id, EmployeDTO employeDTO) {
        Employe existant = employeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employe", id));
        if (employeDTO.getNom() != null && !employeDTO.getNom().trim().isEmpty()) {
            existant.setNom(employeDTO.getNom());
        }
        if (employeDTO.getPrenom() != null && !employeDTO.getPrenom().trim().isEmpty()) {
            existant.setPrenom(employeDTO.getPrenom());
        }
        if (employeDTO.getRole() != null) {
            existant.setRole(employeDTO.getRole());
        }
        Employe updatedEmploye = employeRepository.save(existant);
        return employeMapper.toDTO(updatedEmploye);
    }

    @Override
    public void deleteById(Long id) {
        if (!employeRepository.existsById(id)) {
            throw new ResourceNotFoundException("Employe", id);
        }
        employeRepository.deleteById(id);
    }

    /**
     * 1.4 Affecter un employé à une agence
     * @param employeId l'ID de l'employé
     * @param agenceId l'ID de l'agence
     * @return l'employé modifié
     */
    @Override
    @Transactional
    public EmployeDTO affecterEmployeAAgence(Long employeId, Long agenceId) {
        // Étape 1: Récupérer l'employé
        Employe employe = employeRepository.findById(employeId)
                .orElseThrow(() -> new ResourceNotFoundException("Employe introuvable", employeId));

        // Étape 2: Récupérer l'agence
        Agence agence = agenceRepository.findById(agenceId)
                .orElseThrow(() -> new ResourceNotFoundException("Agence introuvable", agenceId));

        // Étape 3: Vérifier que l'employé n'a pas déjà une agence
        if (employe.getAgence() != null && employe.getAgence().getIdAgence().equals(agenceId)) {
            throw new IllegalArgumentException(
                    "L'employé est déjà affecté à cette agence");
        }

        // Étape 4: Affecter l'agence à l'employé
        employe.setAgence(agence);

        // Étape 5: Enregistrer l'employé
        Employe saved = employeRepository.save(employe);
        
        log.info("Employé {} affecté à l'agence {}", employeId, agenceId);
        return employeMapper.toDTO(saved);
    }

    /**
     * 1.4 Désaffecter un employé d'une agence
     * @param employeId l'ID de l'employé
     * @return l'employé modifié (agence = null)
     */
    @Override
    @Transactional
    public EmployeDTO desaffecterEmployeDeAgence(Long employeId) {
        // Étape 1: Récupérer l'employé
        Employe employe = employeRepository.findById(employeId)
                .orElseThrow(() -> new ResourceNotFoundException("Employe introuvable", employeId));

        // Étape 2: Vérifier qu'il a une agence
        if (employe.getAgence() == null) {
            throw new IllegalArgumentException(
                    "L'employé n'est pas affecté à une agence");
        }

        // Étape 3: Mettre la relation à null
        employe.setAgence(null);

        // Étape 4: Enregistrer l'employé
        Employe saved = employeRepository.save(employe);
        
        log.info("Employé {} désaffecté de son agence", employeId);
        return employeMapper.toDTO(saved);
    }

    // ====== RECHERCHE 4.1 : Méthodes pour les requêtes avancées ======

    @Override
    @Transactional(readOnly = true)
    public List<EmployeDTO> findByAgenceNom(String nomAgence) {
        List<Employe> employes = employeRepository.findByAgenceNom(nomAgence);
        return employes.stream()
                .map(employeMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<EmployeDTO> findByAgenceIdAndRole(Long agenceId, RoleEmploye role) {
        List<Employe> employes = employeRepository.findByAgenceIdAgenceAndRole(agenceId, role);
        return employes.stream()
                .map(employeMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<EmployeDTO> findByNomContaining(String nom) {
        List<Employe> employes = employeRepository.findByNomContaining(nom);
        return employes.stream()
                .map(employeMapper::toDTO)
                .collect(Collectors.toList());
    }
}
