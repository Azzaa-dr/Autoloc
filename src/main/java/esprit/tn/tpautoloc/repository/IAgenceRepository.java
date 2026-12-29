package esprit.tn.tpautoloc.repository;

import esprit.tn.tpautoloc.domain.Agence;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface IAgenceRepository extends JpaRepository<Agence, Long> {

    /**
     * Exercice 5 : Trouver une agence par sa ville
     */
    Optional<Agence> findByVille(String ville);

    /**
     * Exercice 5 : Trouver une agence dont le nom contient une chaîne donnée
     */
    Optional<Agence> findByNomContaining(String nom);
}
