package esprit.tn.tpautoloc.repository;

import esprit.tn.tpautoloc.domain.Employe;
import esprit.tn.tpautoloc.domain.enums.RoleEmploye;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IEmployeRepository extends JpaRepository<Employe, Long> {
    
    /**
     * Trouver tous les employés d'une agence donnée (par le nom de l'agence)
     */
    List<Employe> findByAgenceNom(String nomAgence);
    
    /**
     * Trouver tous les employés d'une agence donnée avec un rôle spécifique
     */
    List<Employe> findByAgenceIdAgenceAndRole(Long agenceId, RoleEmploye role);
    
    /**
     * Trouver tous les employés dont le nom contient une chaîne donnée
     */
    List<Employe> findByNomContaining(String nom);
}
