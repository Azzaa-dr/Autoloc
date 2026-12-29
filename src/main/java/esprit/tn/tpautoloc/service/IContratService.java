package esprit.tn.tpautoloc.service;

import java.time.LocalDate;
import esprit.tn.tpautoloc.web.dto.ChiffreAffaireAgenceDTO;

import java.util.List;
import esprit.tn.tpautoloc.web.dto.ContratDTO;

public interface IContratService {
    ContratDTO create(ContratDTO contratDTO);

    ContratDTO findById(Long id);

    List<ContratDTO> findAll();

    ContratDTO update(Long id, ContratDTO contratDTO);

    void deleteById(Long id);

    /**
     * Exercice 9.1 : chiffre d'affaires par agence
     */
    List<ChiffreAffaireAgenceDTO> chiffreAffaireParAgence();

    /**
     * Exercice 9.2 : contrats arrivant à échéance entre deux dates
     */
    List<ContratDTO> trouverContratsAEcheanceProche(LocalDate aujourdhui, LocalDate dateLimite);
}
