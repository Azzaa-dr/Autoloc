package esprit.tn.tpautoloc.service;

import java.util.List;
import esprit.tn.tpautoloc.domain.enums.RoleEmploye;
import esprit.tn.tpautoloc.web.dto.EmployeDTO;

public interface IEmployeService {
    EmployeDTO create(EmployeDTO employeDTO);

    EmployeDTO findById(Long id);

    List<EmployeDTO> findAll();

    EmployeDTO update(Long id, EmployeDTO employeDTO);

    void deleteById(Long id);

    /**
     * Affecter un employé à une agence
     * @param employeId l'ID de l'employé
     * @param agenceId l'ID de l'agence
     * @return l'employé modifié
     */
    EmployeDTO affecterEmployeAAgence(Long employeId, Long agenceId);

    /**
     * Désaffecter un employé d'une agence
     * @param employeId l'ID de l'employé
     * @return l'employé modifié (agence = null)
     */
    EmployeDTO desaffecterEmployeDeAgence(Long employeId);

    // ====== RECHERCHE 4.1 : Méthodes pour les requêtes avancées ======

    /**
     * Recherche 4.1: Trouver employés d'une agence par nom
     */
    List<EmployeDTO> findByAgenceNom(String nomAgence);

    /**
     * Recherche 4.1: Trouver employés d'une agence avec un rôle spécifique
     */
    List<EmployeDTO> findByAgenceIdAndRole(Long agenceId, RoleEmploye role);

    /**
     * Recherche 4.1: Trouver employés dont le nom contient une chaîne
     */
    List<EmployeDTO> findByNomContaining(String nom);
}
