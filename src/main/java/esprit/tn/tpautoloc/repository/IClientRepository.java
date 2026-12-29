package esprit.tn.tpautoloc.repository;

import esprit.tn.tpautoloc.domain.Client;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface IClientRepository extends JpaRepository<Client, Long> {
    
    /**
     * Trouver un client par son email
     */
    Optional<Client> findByEmail(String email);
    
    /**
     * Trouver un client par son numéro de permis
     */
    Optional<Client> findByNumPermis(String numPermis);
    
    /**
     * Trouver tous les clients dont le nom contient une chaîne donnée
     */
    List<Client> findByNomContaining(String nom);
    
    /**
     * Vérifier si un client existe avec un email donné
     */
    boolean existsByEmail(String email);
}
