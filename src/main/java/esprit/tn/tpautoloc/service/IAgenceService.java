package esprit.tn.tpautoloc.service;

import java.util.List;
import java.util.Optional;
import esprit.tn.tpautoloc.web.dto.AgenceDTO;


public interface IAgenceService {

    AgenceDTO create(AgenceDTO agenceDTO);

    AgenceDTO findById(Long id);

    List<AgenceDTO> findAll();

    AgenceDTO update(Long id, AgenceDTO agenceDTO);

    void deleteById(Long id);

    AgenceDTO desaffecter(Long id);

    /**
     * Exercice 5 : Trouver une agence par sa ville
     */
    Optional<AgenceDTO> findByVille(String ville);

    /**
     * Exercice 5 : Trouver une agence dont le nom contient une chaîne donnée
     */
    Optional<AgenceDTO> findByNomContaining(String nom);
}
