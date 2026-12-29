package esprit.tn.tpautoloc.service;

import java.util.List;
import java.util.Optional;
import esprit.tn.tpautoloc.web.dto.ClientDTO;

public interface IClientService {
    ClientDTO create(ClientDTO clientDTO);

    ClientDTO findById(Long id);

    List<ClientDTO> findAll();

    ClientDTO update(Long id, ClientDTO clientDTO);

    void deleteById(Long id);

    /**
     * Recherche 2.1: Trouver un client par son email
     */
    Optional<ClientDTO> findByEmail(String email);

    /**
     * Recherche 2.1: Trouver un client par son numéro de permis
     */
    Optional<ClientDTO> findByNumPermis(String numPermis);

    /**
     * Recherche 2.1: Trouver tous les clients dont le nom contient une chaîne
     */
    List<ClientDTO> findByNomContaining(String nom);

    /**
     * Recherche 2.1: Vérifier si un client existe avec un email donné
     */
    boolean existsByEmail(String email);
}
